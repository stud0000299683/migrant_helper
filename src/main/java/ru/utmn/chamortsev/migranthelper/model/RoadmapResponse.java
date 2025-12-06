package ru.utmn.chamortsev.migranthelper.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Ответ с дорожной картой")
public class RoadmapResponse {

    @Schema(description = "Персональные данные")
    private PersonalData personalData;

    @Schema(description = "Список шагов дорожной карты")
    private List<RoadmapStep> steps;
}