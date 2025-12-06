package ru.utmn.chamortsev.migranthelper.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "personal_data")
@Data // геттеры, сеттеры, equals, hashCode, toString
@NoArgsConstructor // конструктор по умолчанию
@AllArgsConstructor // конструктор со всеми полями
@Schema(description = "Персональные данные мигранта")
public class PersonalData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Уникальный идентификатор", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Фамилия обязательна")
    @Schema(description = "Фамилия", example = "Иванов", requiredMode = Schema.RequiredMode.REQUIRED)
    private String lastName;

    @NotBlank(message = "Имя обязательно")
    @Schema(description = "Имя", example = "Иван", requiredMode = Schema.RequiredMode.REQUIRED)
    private String firstName;

    @NotBlank(message = "Гражданство обязательно")
    @Schema(description = "Гражданство", example = "Казахстан", requiredMode = Schema.RequiredMode.REQUIRED)
    private String citizenship;

    @NotNull(message = "Дата въезда обязательна")
    @Schema(description = "Дата въезда", example = "2024-01-15", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDate entryDate;

    @Schema(description = "Статус высококвалифицированного специалиста", example = "true")
    private boolean highQualifiedSpecialist;
}