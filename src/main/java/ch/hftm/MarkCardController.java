package ch.hftm;

import java.math.BigDecimal;

import ch.hftm.data.Mark;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MarkCardController {

    @FXML
    private Label exam;

    @FXML
    private Label details;

    @FXML
    private Label grade;

    @FXML
    private VBox gradeBadge;

    public void setMark(Mark mark) {
        String examName = mark.getExam();
        exam.setText(examName == null || examName.isBlank() ? "Unbenannte Prüfung" : examName);
        details.setText(formatWeight(mark.getWeight()));
        grade.setText(BigDecimal.valueOf(mark.getMark()).stripTrailingZeros().toPlainString());
        gradeBadge.getStyleClass().add(getGradeStyleClass(mark.getMark()));
    }

    private String formatWeight(double weight) {
        if (weight == 1.0) {
            return "Normale Gewichtung";
        }
        if (weight == 0.5) {
            return "Halbe Gewichtung";
        }
        return "Gewichtung "
                + BigDecimal.valueOf(weight).stripTrailingZeros().toPlainString();
    }

    private String getGradeStyleClass(double mark) {
        if (mark >= 5.0) {
            return "course-card-average-high";
        }
        if (mark >= 4.0) {
            return "course-card-average-good";
        }
        return "course-card-average-low";
    }
}
