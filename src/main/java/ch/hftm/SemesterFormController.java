package ch.hftm;

import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.TextField;

public class SemesterFormController {

    @FXML
    private DialogPane dialogPane;

    @FXML
    private TextField semesterName;

    private Dialog<Void> dialog;

    @FXML
    public void initialize() {
        // Versteckter Cancel-Button: JavaFX erlaubt dialog.close() (und das X im
        // Fenster) nur, wenn die DialogPane einen Cancel-Button hat.
        Node cancelButton = dialogPane.lookupButton(ButtonType.CANCEL);
        cancelButton.setVisible(false);
        cancelButton.setManaged(false);

        Semester semester = App.getEditObject() instanceof Semester ? (Semester) App.getEditObject() : null;
        if (semester != null) {
            semesterName.setText(semester.getName());
        }
    }

    public void setDialog(Dialog<Void> dialog) {
        this.dialog = dialog;
    }

    @FXML
    private void saveSemester() {
        String name = semesterName.getText();
        if (name != null && !name.isBlank()) {
            Semester semester = App.getEditObject() instanceof Semester ? (Semester) App.getEditObject() : null;
            if (semester != null) {
                semester.setName(name);
                User user = App.getClient().saveSemester(semester, App.getUser().getId());
                App.setUser(user);
                if (dialog != null)
                    dialog.close();
            }
        } else {
            App.showError("Bitte gib einen gültigen Namen für das Schuljahr ein.");
        }
    }

    @FXML
    private void deleteSemester() {
        Semester semester = App.getEditObject() instanceof Semester ? (Semester) App.getEditObject() : null;
        if (semester != null) {
            User user = App.getClient().deleteSemester(semester.getId(), App.getUser().getId());
            App.setUser(user);
            if (dialog != null)
                dialog.close();
        }
    }
}
