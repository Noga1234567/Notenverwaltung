package ch.hftm;

import java.io.IOException;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class HomeController {

    @FXML
    private AnchorPane homeRoot;

    @FXML
    private Label username;

    @FXML
    private SemesterCardController currentSemesterCardController;

    @FXML
    public void initialize() {
        User user = App.getUser();
        username.setText(user.getUsername());

        Semester currentSemester = user.getCurrentSemester();
        currentSemesterCardController.setSemester(currentSemester, false, null);
    }

    @FXML
    private void showSemesters() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HomeController.class.getResource("/semester-dialog.fxml"));
        DialogPane dialogPane = loader.load();
        SemesterDialogController dialogController = loader.getController();
        Dialog<Void> dialog = new Dialog<>();
        dialogController.setUser(App.getUser(), dialog);

        dialog.initOwner(homeRoot.getScene().getWindow());
        dialog.setTitle("Deine Schuljahre");
        dialog.setDialogPane(dialogPane);

        dialogPane.getButtonTypes().add(ButtonType.CLOSE);
        Node closeButton = dialogPane.lookupButton(ButtonType.CLOSE);
        closeButton.setVisible(false);
        closeButton.setManaged(false);

        dialog.setResizable(false);
        dialog.setWidth(580);
        dialog.setHeight(650);
        dialog.setOnShown(event -> {
            var window = dialog.getDialogPane().getScene().getWindow();
            window.setOnCloseRequest(closeEvent -> {
                closeEvent.consume();
                window.hide();
            });
        });
        dialog.setOnCloseRequest((event) -> {
            currentSemesterCardController.setSemester(App.getUser().getCurrentSemester(), false, null);
        });
        dialog.show();
    }
    
    @FXML
    private void showCourses() throws IOException {
        Semester currentSemester = App.getUser().getCurrentSemester();
        if (currentSemester == null) {
            showSemesters();
            return;
        }
        App.setSemesterScene(currentSemester.getId());
    }
    
    @FXML
    private void showCourseForm() throws IOException {
        App.setEditObject(new Course());
        CourseFormDialog.show(homeRoot.getScene().getWindow(), (event) -> {
                initialize();
        });
    }

    @FXML
    private void showMarkForm() throws IOException {
        App.setEditObject(new Mark());
        MarkFormDialog.show(
                homeRoot.getScene().getWindow(),
                "Note hinzufügen",
                App.getUser().getCurrentSemester(),
                null,
                null,
                (event) -> {
                    initialize();
                }
        );
    }
    
    @FXML
    private void logout() throws IOException {
        App.setUser(null);
        App.setSceneRoot("login");
    }
}
