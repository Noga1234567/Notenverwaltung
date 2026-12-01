package ch.hftm;

import java.io.IOException;

import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HomeController {

    @FXML
    private Label username;

    @FXML
    private Label semesterName;

    @FXML
    private Label semesterCourseCount;

    @FXML
    public void initialize() {
        User user = App.getUser();
        username.setText(user.getUsername());

        Semester currentSemester = user.getCurrentSemester();

        if (currentSemester == null) {
            semesterName.setText("Kein aktuelles Semester");
            semesterCourseCount.setText("0 Fächer");
            return;
        }

        int courseCount = currentSemester.getCourses().size();
        semesterName.setText(currentSemester.getName());
        semesterCourseCount.setText(courseCount == 1 ? "1 Fach" : courseCount + " Fächer");
    }

    @FXML
    private void showCourses() throws IOException {
        App.setSceneRoot("overview");
    }

    @FXML
    private void logout() throws IOException {
        App.setUser(null);
        App.setSceneRoot("login");
    }
}
