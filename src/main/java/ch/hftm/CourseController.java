package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.DialogEvent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CourseController {

    @FXML
    private Label courseName;

    @FXML
    private VBox markCards;

    private Semester selSemester;

    private Course selCourse;

    private int courseId;

    public void setCourseId(int courseId) throws IOException, IllegalArgumentException {
        this.courseId = courseId;
        User user = Objects.requireNonNull(App.getUser(), "No active user");

        for (Semester semester : user.getSemester()) {
            for (Course course : semester.getCourses()) {
                if (course.getId() == courseId) {
                    selSemester = semester;
                    courseName.setText(course.getName());
                    populateMarkCards(semester, course);
                    selCourse = course;
                    return;
                }
            }
        }

        throw new IllegalArgumentException("Course not found for the current user: " + courseId);
    }

    private void populateMarkCards(Semester semester, Course course) throws IOException {
        markCards.getChildren().clear();
        boolean hasMarks = false;

        for (Mark mark : course.getMarks()) {
            hasMarks = true;
            FXMLLoader loader = new FXMLLoader(
                    MarkCardController.class.getResource("/components/MarkCard.fxml"));
            HBox card = loader.load();
            MarkCardController controller = loader.getController();
            controller.setMark(mark, semester, course);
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
        App.setSemesterScene(selSemester.getId());
    }

    @FXML
    private void showMarkForm() throws IOException {
        App.setEditObject(new Mark());
        MarkFormDialog.show(
                courseName.getScene().getWindow(),
                "Note hinzufügen",
                selSemester,
                selCourse,
                null,
                getReloadEvent());
    }

    @FXML
    private void editCourse() throws IOException {
        App.setEditObject(selCourse);
        CourseFormDialog.show(courseName.getScene().getWindow(), selSemester, getReloadEvent());
    }

    private EventHandler<DialogEvent> getReloadEvent() {
        return (event) -> {
            try {
                setCourseId(courseId);
            } catch (IOException | IllegalArgumentException e) {
                try {
                    App.setSceneRoot("home");
                } catch (IOException ex) {
                    System.out.println("Could not load home view: " + ex.getMessage());
                    App.showError(App.VIEW_ERROR);
                }
            }
        };
    }
}
