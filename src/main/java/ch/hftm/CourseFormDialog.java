package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.User;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.stage.Window;

final class CourseFormDialog {

    private CourseFormDialog() {
    }

    static void show(Window owner) throws IOException {
        User user = Objects.requireNonNull(App.getUser(), "No active user");
        FXMLLoader loader = new FXMLLoader(
                CourseFormDialog.class.getResource("/course-form.fxml")
        );
        DialogPane dialogPane = loader.load();
        CourseFormController controller = loader.getController();
        controller.setSemesters(user.getSemester(), user.getCurrentSemester());

        Dialog<Void> dialog = new Dialog<>();
        dialog.initOwner(owner);
        dialog.setTitle("Fach hinzufügen / bearbeiten");
        dialog.setDialogPane(dialogPane);
        dialog.setResizable(false);
        dialog.setWidth(600);
        dialog.setOnShown(event -> {
            var window = dialog.getDialogPane().getScene().getWindow();
            window.setOnCloseRequest(closeEvent -> {
                closeEvent.consume();
                window.hide();
            });
        });
        dialog.show();
    }
}
