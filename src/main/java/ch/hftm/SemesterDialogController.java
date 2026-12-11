package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SemesterDialogController {

    @FXML
    private VBox semesterCards;

    private Dialog<Void> dialog;

    public void setUser(User user, Dialog<Void> dialog) throws IOException {
        Objects.requireNonNull(user, "user");
        this.dialog = dialog;
        semesterCards.getChildren().clear();
        Semester currentSemester = user.getCurrentSemester();

        if (user.getSemester().isEmpty()) {
            Label emptyState = new Label("Keine Semester vorhanden.");
            emptyState.getStyleClass().add("semester-empty");
            semesterCards.getChildren().add(emptyState);
            return;
        }

        for (Semester semester : user.getSemester()) {
            FXMLLoader loader = new FXMLLoader(
                    SemesterCardController.class.getResource("/components/SemesterCard.fxml")
            );
            HBox card = loader.load();
            SemesterCardController cardController = loader.getController();
            cardController.setSemester(semester, semester == currentSemester, dialog);
            semesterCards.getChildren().add(card);
        }
    }

    @FXML
    private void showSemesterForm() throws IOException {
        App.setEditObject(new Semester());
        FXMLLoader loader = new FXMLLoader(
                SemesterFormController.class.getResource("/semester-form.fxml")
        );
        DialogPane dialogPane = loader.load();

        Dialog<Void> dialog = new Dialog<>();
        SemesterFormController controller = loader.getController();
        controller.setDialog(dialog);
        dialog.initOwner(semesterCards.getScene().getWindow());
        dialog.setTitle("Schuljahr hinzufügen");
        dialog.setDialogPane(dialogPane);
        dialog.setResizable(false);
        dialog.setWidth(520);
        dialog.setOnHidden(event -> {
            try {
                setUser(App.getUser(), this.dialog);
            } catch (IOException e) {
                System.out.println("Could not reload semesters: " + e.getMessage());
                App.showError(App.VIEW_ERROR);
            }
        });
        dialog.show();
    }
}
