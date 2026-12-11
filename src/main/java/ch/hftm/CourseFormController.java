package ch.hftm;

import java.util.List;

import ch.hftm.data.Course;
import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

public class CourseFormController {

    @FXML
    private ComboBox<Semester> semesterSelect;

    @FXML
    private TextField courseNumber;

    @FXML
    private TextField courseName;

    private Dialog<Void> dialog;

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

        Course course = (Course) App.getEditObject();
        courseNumber.setText(course.getNumber());
        courseName.setText(course.getName());

    }

    public void setSemesters(List<Semester> semesters, Semester currentSemester, Dialog<Void> dialog) {
        semesterSelect.getItems().setAll(semesters);
        semesterSelect.setValue(currentSemester);
        this.dialog = dialog;
    }

    @FXML
    private void saveCourse() {
        String number = courseNumber.getText();
        String name = courseName.getText();
        Semester semester = semesterSelect.getValue();
        if (name != null && !name.isEmpty() && semester != null) {
            Course course = App.getEditObject() instanceof Course ? (Course) App.getEditObject() : null;
            if (course != null) {
                course.setNumber(number);
                course.setName(name);
                User user = App.getClient().saveCourse(course, semester.getId(), App.getUser().getId());
                if (App.updateUser(user) && dialog != null)
                    dialog.close();
            }
        } else {
            App.showError("Bitte gib einen gültigen Namen für das Fach ein und wähle ein Schuljahr.");
        }
    }

    @FXML
    private void deleteCourse() {
        Course course = App.getEditObject() instanceof Course ? (Course) App.getEditObject() : null;
        if (course != null && course.getId() != null) {
            User user = App.getClient().deleteCourse(course.getId(), App.getUser().getId());
            if (App.updateUser(user) && dialog != null)
                dialog.close();
        }
    }
}
