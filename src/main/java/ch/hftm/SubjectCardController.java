package ch.hftm;

import java.util.Locale;

import ch.hftm.data.Course;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SubjectCardController {

    @FXML
    private Label name;

    @FXML
    private Label markCount;

    @FXML
    private Label average;

    @FXML
    private VBox averageBadge;

    public void setCourse(Course course) {
        name.setText(course.getName());
        int count = course.getMarks().size();
        markCount.setText(count == 1 ? "1 Note" : count + " Noten");

        Double grade = course.getAverage();
        if (grade == null) {
            average.setText("-");
            averageBadge.getStyleClass().add("subject-card-average-empty");
        } else {
            average.setText(String.format(Locale.ROOT, "%.1f", grade));
            averageBadge.getStyleClass().add(getAverageStyleClass(grade));
        }
    }

    private String getAverageStyleClass(double grade) {
        if (grade >= 5.0) {
            return "subject-card-average-high";
        }
        if (grade >= 4.0) {
            return "subject-card-average-good";
        }
        return "subject-card-average-low";
    }
}
