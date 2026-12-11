package ch.hftm;

import ch.hftm.data.Semester;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SemesterCardController {

    @FXML
    private HBox card;

    @FXML
    private Label name;

    @FXML
    private Label courseCount;

    @FXML
    private VBox currentBadge;

    @FXML
    private Label semesterAverage;

    public void setSemester(Semester semester, boolean showCurrentBadge, Dialog<Void> dialog) {
        if (semester == null) {
            name.setText("Kein aktuelles Semester");
            courseCount.setText("0 Fächer");
            semesterAverage.setText("-");
        } else {
            name.setText(semester.getName());
            int count = semester.getCourses().size();
            courseCount.setText(count == 1 ? "1 Fach" : count + " Fächer");
            semesterAverage.setText(semester.getAverageString());
        }

        currentBadge.setVisible(showCurrentBadge);
        currentBadge.setManaged(showCurrentBadge);
        if (dialog != null) {
            card.setOnMouseClicked(event -> {
                if (!semester.getId().equals(App.getUser().getCurrentSemesterId())) {
                    if (App.getClient().setCurrentSemesterId(App.getUser().getId(), semester.getId())) {
                        App.getUser().setCurrentSemesterId(semester.getId());
                        dialog.close();
                    } else {
                        App.showError("Das Schuljahr konnte nicht gewechselt werden. Bitte versuche es erneut.");
                    }
                }
            });
            card.setCursor(Cursor.HAND);
        }
    }

}
