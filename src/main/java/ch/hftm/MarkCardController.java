package ch.hftm;

import java.io.IOException;
import java.math.BigDecimal;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MarkCardController {

    @FXML
    private HBox card;

    @FXML
    private Label exam;

    @FXML
    private Label details;

    @FXML
    private Label grade;

    @FXML
    private VBox gradeBadge;

    private Mark mark;
    private Semester semester;
    private Course course;

    public void setMark(Mark mark, Semester semester, Course course) {
        this.mark = mark;
        this.semester = semester;
        this.course = course;
        card.setCursor(Cursor.HAND);

        String examName = mark.getExam();
        exam.setText(examName == null || examName.isBlank() ? "Unbenannte Prüfung" : examName);
        details.setText(formatWeight(mark.getWeight()));
        grade.setText(BigDecimal.valueOf(mark.getMark()).stripTrailingZeros().toPlainString());
        gradeBadge.getStyleClass().add(getGradeStyleClass(mark.getMark()));
    }

    @FXML
    private void editMark(MouseEvent event) throws IOException {
        if (event.getButton() == MouseButton.PRIMARY) {
            App.setEditObject(mark);
            MarkFormDialog.show(
                    card.getScene().getWindow(),
                    "Note bearbeiten",
                    semester,
                    course,
                    mark,
                    (e) -> {
                        try {
                            App.setCourseScene(course.getId());
                        } catch (IOException ex) {
                            try {
                                App.setSceneRoot("home");
                            } catch (IOException e1) {
                                System.out.println("Could not load home view: " + e1.getMessage());
                                App.showError(App.VIEW_ERROR);
                            }
                        }
                    }

            );
        }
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
