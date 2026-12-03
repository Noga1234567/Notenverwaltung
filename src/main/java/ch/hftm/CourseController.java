package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CourseController {

    @FXML
    private Label courseName;

    @FXML
    private VBox markCards;

    private int semesterId;

    public void setCourseId(int courseId) throws IOException {
        User user = Objects.requireNonNull(App.getUser(), "No active user");

        for (Semester semester : user.getSemester()) {
            for (Course course : semester.getCourses()) {
                if (course.getId() == courseId) {
                    semesterId = semester.getId();
                    courseName.setText(course.getName());
                    populateMarkCards(course.getMarks());
                    return;
                }
            }
        }

        throw new IllegalArgumentException("Course not found for the current user: " + courseId);
    }

    private void populateMarkCards(Iterable<Mark> marks) throws IOException {
        markCards.getChildren().clear();
        boolean hasMarks = false;

        for (Mark mark : marks) {
            hasMarks = true;
            FXMLLoader loader = new FXMLLoader(
                    MarkCardController.class.getResource("/components/MarkCard.fxml")
            );
            HBox card = loader.load();
            MarkCardController controller = loader.getController();
            controller.setMark(mark);
            markCards.getChildren().add(card);
        }

        if (!hasMarks) {
            Label emptyState = new Label("Keine Noten vorhanden.");
            emptyState.getStyleClass().add("semester-empty");
            markCards.getChildren().add(emptyState);
        }
    }

    @FXML
    private void goBack() throws IOException {
        App.setSemesterScene(semesterId);
    }
}
