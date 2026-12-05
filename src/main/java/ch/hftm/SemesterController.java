package ch.hftm;

import java.io.IOException;

import ch.hftm.data.Course;
import ch.hftm.data.Semester;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SemesterController {

    @FXML
    private Label semesterName;

    @FXML
    private VBox courseCards;

    private int semesterId;

    public void setSemesterId(int semesterId) throws IOException {
        Semester semester = App.getUser().getSemester().stream()
                .filter(candidate -> candidate.getId() == semesterId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Semester not found for the current user: " + semesterId));

        this.semesterId = semesterId;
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
                    CourseCardController.class.getResource("/components/CourseCard.fxml"));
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
        App.setEditObject(new Course());
        CourseFormDialog.show(semesterName.getScene().getWindow(), (event) -> {
                try {
                    setSemesterId(semesterId);
                } catch (IOException e) {
                    System.out.println("Fehler beim Neuladen der Seite");
                }
        });
    }

    @FXML
    private void editSemester() throws IOException {
        App.setEditObject(App.getUser().getCurrentSemester());
        FXMLLoader loader = new FXMLLoader(
                SemesterFormController.class.getResource("/semester-form.fxml"));
        DialogPane dialogPane = loader.load();

        Dialog<Void> dialog = new Dialog<>();
        SemesterFormController controller = loader.getController();
        controller.setDialog(dialog);
        dialog.initOwner(courseCards.getScene().getWindow());
        dialog.setTitle("Schuljahr bearbeiten");
        dialog.setDialogPane(dialogPane);
        dialog.setResizable(false);
        dialog.setWidth(520);
        dialog.setOnCloseRequest((event) -> {
            Semester semester = App.getUser().getSemester().stream()
                    .filter(s -> s.getId() == semesterId)
                    .findFirst()
                    .orElse(null);
            if (semester != null) {
                semesterName.setText(semester.getName());
            } else {
                try {
                    App.setSceneRoot("home");
                } catch (IOException e) {
                    System.out.println("Home konnte nicht geladen werden");
                }
            }
            
        });
        dialog.show();
    }

}
