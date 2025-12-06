package ru.utmn.chamortsev.migranthelper.controller;
import ru.utmn.chamortsev.migranthelper.model.PersonalData;
import ru.utmn.chamortsev.migranthelper.model.RoadmapResponse;
import ru.utmn.chamortsev.migranthelper.repository.PersonalDataRepository;
import ru.utmn.chamortsev.migranthelper.service.RoadmapService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api")
@Tag(name = "Migrant Helper API", description = "API для работы с персональными данными и генерации дорожных карт")
public class PersonalDataController {

    private final PersonalDataRepository personalDataRepository;
    private final RoadmapService roadmapService;

    public PersonalDataController(PersonalDataRepository personalDataRepository,
                                  RoadmapService roadmapService) {
        this.personalDataRepository = personalDataRepository;
        this.roadmapService = roadmapService;
    }

    @GetMapping("/form")
    @Operation(summary = "Отобразить форму ввода данных", description = "Возвращает HTML форму для ввода персональных данных")
    public String showForm(Model model) {
        model.addAttribute("personalData", new PersonalData());
        model.addAttribute("countries", getCountriesList());
        return "personal-data-form";
    }

    @PostMapping("/save")
    @Operation(summary = "Сохранить персональные данные", description = "Сохраняет введенные персональные данные и возвращает страницу подтверждения")
    public String savePersonalData(@Valid @ModelAttribute PersonalData personalData,
                                   BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("countries", getCountriesList());
            return "personal-data-form";
        }

        PersonalData savedData = personalDataRepository.save(personalData);
        model.addAttribute("personalData", savedData);
        return "confirmation";
    }

    @GetMapping("/roadmap/{id}")
    @Operation(summary = "Получить дорожную карту по ID", description = "Генерирует и отображает дорожную карту на основе сохраненных данных")
    public String getRoadmap(
            @Parameter(description = "ID персональных данных", example = "1", required = true)
            @PathVariable Long id, Model model) {
        PersonalData personalData = personalDataRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Данные не найдены"));

        RoadmapResponse roadmap = roadmapService.generateRoadmap(personalData);
        model.addAttribute("roadmap", roadmap);
        return "roadmap";
    }

    // REST API endpoint
    @PostMapping("/roadmap/generate")
    @ResponseBody
    @Operation(summary = "Сгенерировать дорожную карту (REST API)", description = "Генерирует дорожную карту на основе переданных персональных данных и возвращает JSON")
    public RoadmapResponse generateRoadmapApi(
            @Parameter(description = "Персональные данные для генерации дорожной карты", required = true)
            @Valid @RequestBody PersonalData personalData) {
        return roadmapService.generateRoadmap(personalData);
    }

    // Дополнительный REST endpoint для получения всех записей
    @GetMapping("/all")
    @ResponseBody
    @Operation(summary = "Получить все персональные данные", description = "Возвращает список всех сохраненных персональных данных")
    public List<PersonalData> getAllPersonalData() {
        return personalDataRepository.findAll();
    }

    // Дополнительный REST endpoint для получения по ID
    @GetMapping("/{id}")
    @ResponseBody
    @Operation(summary = "Получить персональные данные по ID", description = "Возвращает персональные данные по указанному ID")
    public PersonalData getPersonalDataById(
            @Parameter(description = "ID персональных данных", example = "1", required = true)
            @PathVariable Long id) {
        return personalDataRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Данные не найдены"));
    }

    private List<String> getCountriesList() {
        return List.of(
                "Азербайджан", "Армения", "Беларусь", "Казахстан", "Кыргызстан",
                "Молдова", "Таджикистан", "Узбекистан", "Украина", "Другая страна"
        );
    }
}