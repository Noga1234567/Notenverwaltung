package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.stage.Window;

final class MarkFormDialog {

    private MarkFormDialog() {
    }

    static void show(Window owner, String title, Semester semester, Course course, Mark mark) throws IOException {
        User user = Objects.requireNonNull(App.getUser(), "No active user");
        FXMLLoader loader = new FXMLLoader(MarkFormDialog.class.getResource("/mark-form.fxml"));
        DialogPane dialogPane = loader.load();
        MarkFormController controller = loader.getController();
        controller.setFormData(user.getSemester(), semester, course, mark);

        Dialog<Void> dialog = new Dialog<>();
        dialog.initOwner(owner);
        dialog.setTitle(title);
        dialog.setDialogPane(dialogPane);
        dialog.setResizable(false);
        dialog.setWidth(520);
        dialog.setOnShown(event -> {
            Window window = dialog.getDialogPane().getScene().getWindow();
            window.setOnCloseRequest(closeEvent -> {
                closeEvent.consume();
                window.hide();
            });
        });
        dialog.show();
    }
}
