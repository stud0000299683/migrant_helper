package ru.utmn.chamortsev.migranthelper.service;


import ru.utmn.chamortsev.migranthelper.model.PersonalData;
import ru.utmn.chamortsev.migranthelper.model.RoadmapStep;
import ru.utmn.chamortsev.migranthelper.model.RoadmapResponse;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class RoadmapService {

    public RoadmapResponse generateRoadmap(PersonalData personalData) {
        List<RoadmapStep> steps = new ArrayList<>();
        int order = 1;

        // Базовые шаги для всех
        steps.add(new RoadmapStep(
                "Регистрация по месту пребывания",
                "Необходимо зарегистрироваться по месту пребывания в течение 7 рабочих дней",
                personalData.getEntryDate().plusDays(7),
                order++
        ));

        // Шаги в зависимости от гражданства
        if (isVisaFreeCountry(personalData.getCitizenship())) {
            steps.addAll(getVisaFreeRequirements(personalData, order));
            order += 2;
        } else {
            steps.addAll(getVisaRequirements(personalData, order));
            order += 3;
        }

        // Дополнительные требования для высококвалифицированных специалистов
        if (personalData.isHighQualifiedSpecialist()) {
            steps.add(new RoadmapStep(
                    "Оформление патента для ВКС",
                    "Оформление патента для высококвалифицированного специалиста",
                    personalData.getEntryDate().plusDays(30),
                    order++
            ));
        }

        return new RoadmapResponse(personalData, steps);
    }

    private boolean isVisaFreeCountry(String citizenship) {
        List<String> visaFreeCountries = List.of(
                "Азербайджан", "Армения", "Беларусь", "Казахстан",
                "Кыргызстан", "Молдова", "Таджикистан", "Узбекистан", "Украина"
        );
        return visaFreeCountries.contains(citizenship);
    }

    private List<RoadmapStep> getVisaFreeRequirements(PersonalData data, int startOrder) {
        List<RoadmapStep> steps = new ArrayList<>();

        steps.add(new RoadmapStep(
                "Оформление патента на работу",
                "Необходимо оформить патент на работу в течение 30 дней",
                data.getEntryDate().plusDays(30),
                startOrder
        ));

        steps.add(new RoadmapStep(
                "Продление временного пребывания",
                "Подача документов для продления временного пребывания",
                data.getEntryDate().plusDays(90),
                startOrder + 1
        ));

        return steps;
    }

    private List<RoadmapStep> getVisaRequirements(PersonalData data, int startOrder) {
        List<RoadmapStep> steps = new ArrayList<>();

        steps.add(new RoadmapStep(
                "Оформление разрешения на временное проживание",
                "Подача документов на РВП",
                data.getEntryDate().plusDays(90),
                startOrder
        ));

        steps.add(new RoadmapStep(
                "Оформление вида на жительство",
                "Подача документов на ВНЖ",
                data.getEntryDate().plusYears(1),
                startOrder + 1
        ));

        steps.add(new RoadmapStep(
                "Подача на гражданство",
                "Подача документов на получение гражданства РФ",
                data.getEntryDate().plusYears(3),
                startOrder + 2
        ));

        return steps;
    }
}