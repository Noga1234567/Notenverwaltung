package ch.hftm;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

public class SemesterFormController {

    @FXML
    private TextField semesterName;

    @FXML
    public void initialize() {
        Semester semester = App.getEditObject() instanceof Semester ? (Semester) App.getEditObject() : null;
        if (semester != null) {
            semesterName.setText(semester.getName());
        }
    }

    @FXML
    private void saveSemester() {
        String name = semesterName.getText();
        if (name == null || name.isBlank()) {
            App.showError("Bitte gib einen gültigen Namen für das Schuljahr ein.");
            return;
        }

        Semester semester = App.getEditObject() instanceof Semester ? (Semester) App.getEditObject() : null;
        if (semester != null) {
            semester.setName(name);
            User user = App.getClient().saveSemester(semester, App.getUser().getId());
            App.setUser(user);

        }
    }
}
