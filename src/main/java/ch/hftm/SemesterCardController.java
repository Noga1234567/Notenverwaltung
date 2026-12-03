package ch.hftm;

import ch.hftm.data.Semester;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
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

    public void setSemester(Semester semester, boolean showCurrentBadge) {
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
    }

    public void setOnClick(EventHandler<MouseEvent> handler) {
        card.setOnMouseClicked(handler);
        card.setCursor(Cursor.HAND);
    }
}
