package ch.hftm;

import java.io.IOException;
import java.util.Objects;

import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SemesterDialogController {

    @FXML
    private VBox semesterCards;

    public void setUser(User user) throws IOException {
        Objects.requireNonNull(user, "user");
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
            cardController.setSemester(semester, semester == currentSemester);
            semesterCards.getChildren().add(card);
        }
    }
}
