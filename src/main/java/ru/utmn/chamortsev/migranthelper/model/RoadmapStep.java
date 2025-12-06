package ru.utmn.chamortsev.migranthelper.model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDate;


@Schema(description = "Шаг дорожной карты")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoadmapStep {

    @Schema(description = "Название шага", example = "Регистрация по месту пребывания")
    private String title;

    @Schema(description = "Описание шага", example = "Необходимо зарегистрироваться по месту пребывания в течение 7 рабочих дней")
    private String description;

    @Schema(description = "Срок выполнения", example = "2024-01-22")
    private LocalDate deadline;

    @Schema(description = "Порядковый номер шага", example = "1")
    private int orderNumber;

/*

    public RoadmapStep() {
    }

    public RoadmapStep(String title, String description, LocalDate deadline, int orderNumber) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.orderNumber = orderNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RoadmapStep that = (RoadmapStep) o;
        return orderNumber == that.orderNumber &&
                Objects.equals(title, that.title) &&
                Objects.equals(description, that.description) &&
                Objects.equals(deadline, that.deadline);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description, deadline, orderNumber);
    }

    @Override
    public String toString() {
        return "RoadmapStep{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", deadline=" + deadline +
                ", orderNumber=" + orderNumber +
                '}';
    }
 */
}
