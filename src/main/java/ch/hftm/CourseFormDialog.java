package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogEvent;
import javafx.scene.control.DialogPane;
import javafx.stage.Window;

final class CourseFormDialog {

    private CourseFormDialog() {
    }

    static void show(Window owner, Semester selectedSemester, EventHandler<DialogEvent> closeDialogEvent)
            throws IOException {
        User user = Objects.requireNonNull(App.getUser(), "No active user");
        FXMLLoader loader = new FXMLLoader(
                CourseFormDialog.class.getResource("/course-form.fxml")
        );
        DialogPane dialogPane = loader.load();
        Dialog<Void> dialog = new Dialog<>();

        CourseFormController controller = loader.getController();
        controller.setSemesters(user.getSemester(), selectedSemester, dialog);

        dialog.initOwner(owner);
        dialog.setTitle("Fach hinzufügen / bearbeiten");
        dialog.setDialogPane(dialogPane);
        dialogPane.getButtonTypes().add(ButtonType.CANCEL);
        Node cancelButton = dialogPane.lookupButton(ButtonType.CANCEL);
        cancelButton.setVisible(false);
        cancelButton.setManaged(false);
        dialog.setResizable(false);
        dialog.setWidth(520);
        dialog.setOnShown(event -> {
            var window = dialog.getDialogPane().getScene().getWindow();
            window.setOnCloseRequest(closeEvent -> {
                closeEvent.consume();
                window.hide();
            });
        });
        if (closeDialogEvent != null)
            dialog.setOnCloseRequest(closeDialogEvent);
        
        dialog.show();
    }
}
