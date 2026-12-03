package ch.hftm;

import java.util.List;

import ch.hftm.data.Semester;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

public class CourseFormController {

    @FXML
    private ComboBox<Semester> semesterSelect;

    @FXML
    private TextField courseName;

    @FXML
    public void initialize() {
        semesterSelect.setConverter(new StringConverter<>() {
            @Override
            public String toString(Semester semester) {
                return semester == null ? "" : semester.getName();
            }

            @Override
            public Semester fromString(String value) {
                return semesterSelect.getItems().stream()
                        .filter(semester -> semester.getName().equals(value))
                        .findFirst()
                        .orElse(null);
            }
        });
    }

    public void setSemesters(List<Semester> semesters, Semester currentSemester) {
        semesterSelect.getItems().setAll(semesters);
        semesterSelect.setValue(currentSemester);
    }
}
