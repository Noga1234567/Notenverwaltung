package ch.hftm;

import java.io.IOException;
import java.util.Locale;

import ch.hftm.data.Course;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CourseCardController {

    @FXML
    private HBox card;

    @FXML
    private Label name;

    @FXML
    private Label markCount;

    @FXML
    private Label average;

    @FXML
    private VBox averageBadge;

    private Course course;

    public void setCourse(Course course) {
        this.course = course;
        card.setCursor(Cursor.HAND);
        name.setText(course.getName());
        int count = course.getMarks().size();
        markCount.setText(count == 1 ? "1 Note" : count + " Noten");

        Double grade = course.getAverage();
        if (grade == null) {
            average.setText("-");
            averageBadge.getStyleClass().add("course-card-average-empty");
        } else {
            average.setText(String.format(Locale.ROOT, "%.1f", grade));
            averageBadge.getStyleClass().add(getAverageStyleClass(grade));
        }
    }

    @FXML
    private void openCourse(MouseEvent event) throws IOException {
        if (event.getButton() == MouseButton.PRIMARY) {
            App.setCourseScene(course.getId());
        }
    }

    private String getAverageStyleClass(double grade) {
        if (grade >= 5.0) {
            return "course-card-average-high";
        }
        if (grade >= 4.0) {
            return "course-card-average-good";
        }
        return "course-card-average-low";
    }
}
