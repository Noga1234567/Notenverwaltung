package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.Course;
import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SemesterController {

    @FXML
    private Label semesterName;

    @FXML
    private VBox courseCards;

    public void setSemesterId(int semesterId) throws IOException {
        User user = Objects.requireNonNull(App.getUser(), "No active user");
        Semester semester = user.getSemester().stream()
                .filter(candidate -> candidate.getId() == semesterId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Semester not found for the current user: " + semesterId
                ));

        semesterName.setText(semester.getName());
        courseCards.getChildren().clear();

        if (semester.getCourses().isEmpty()) {
            Label emptyState = new Label("Keine Fächer vorhanden.");
            emptyState.getStyleClass().add("semester-empty");
            courseCards.getChildren().add(emptyState);
            return;
        }

        for (Course course : semester.getCourses()) {
            FXMLLoader loader = new FXMLLoader(
                    CourseCardController.class.getResource("/components/CourseCard.fxml")
            );
            HBox card = loader.load();
            CourseCardController cardController = loader.getController();
            cardController.setCourse(course);
            courseCards.getChildren().add(card);
        }
    }

    @FXML
    private void goBack() throws IOException {
        App.setSceneRoot("home");
    }

    @FXML
    private void showCourseForm() throws IOException {
        CourseFormDialog.show(semesterName.getScene().getWindow());
    }
}
