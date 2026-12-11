package ch.hftm;

import java.math.BigDecimal;
import java.util.List;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

public class MarkFormController {

    private static final List<Double> WEIGHT_OPTIONS = List.of(0.25, 0.33, 0.5, 1.0, 1.5, 2.0);

    @FXML
    private ComboBox<Semester> semesterSelect;

    @FXML
    private ComboBox<Course> courseSelect;

    @FXML
    private TextField markValue;

    @FXML
    private TextField examName;

    @FXML
    private ComboBox<Double> weightSelect;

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
        courseSelect.setConverter(new StringConverter<>() {
            @Override
            public String toString(Course course) {
                return course == null ? "" : course.getName();
            }

            @Override
            public Course fromString(String value) {
                return courseSelect.getItems().stream()
                        .filter(course -> course.getName().equals(value))
                        .findFirst()
                        .orElse(null);
            }
        });
        weightSelect.setConverter(new StringConverter<>() {
            @Override
            public String toString(Double weight) {
                return weight == null ? "" : formatWeight(weight);
            }

            @Override
            public Double fromString(String value) {
                return weightSelect.getItems().stream()
                        .filter(weight -> formatWeight(weight).equals(value))
                        .findFirst()
                        .orElse(null);
            }
        });
        semesterSelect.valueProperty().addListener(
                (observable, oldValue, newValue) -> updateCourseOptions(newValue, null));
    }

    public void setFormData(
            List<Semester> semesters,
            Semester selectedSemester,
            Course selectedCourse,
            Mark mark,
            Dialog<Void> dialog) {
        semesterSelect.getItems().setAll(semesters);
        weightSelect.getItems().setAll(WEIGHT_OPTIONS);
        semesterSelect.setValue(selectedSemester);
        updateCourseOptions(selectedSemester, selectedCourse);

        this.dialog = dialog;

        if (mark != null) {
            markValue.setText(String.format(java.util.Locale.ROOT, "%.2f", mark.getMark()));
            examName.setText(mark.getExam());
            weightSelect.setValue(mark.getWeight());
        } else {
            markValue.clear();
            examName.clear();
            weightSelect.setValue(1.0);
        }
    }

    private void updateCourseOptions(Semester semester, Course preferredCourse) {
        courseSelect.setValue(null);
        courseSelect.getItems().clear();
        if (semester != null) {
            courseSelect.getItems().setAll(semester.getCourses());
            if (preferredCourse != null) {
                Course matchingCourse = semester.getCourses().stream()
                        .filter(course -> course.getId().equals(preferredCourse.getId()))
                        .findFirst()
                        .orElse(null);
                if (matchingCourse != null) {
                    courseSelect.setValue(matchingCourse);
                    return;
                }
            }
            courseSelect.getSelectionModel().selectFirst();
        }
    }

    private static String formatWeight(double weight) {
        if (weight == 0.25)
            return "Viertel (×0.25)";
        if (weight == 0.33)
            return "Drittel (×0.33)";
        if (weight == 0.5)
            return "Halb (×0.5)";
        if (weight == 1.0)
            return "Normal (×1)";
        if (weight == 1.5)
            return "Eineinhalb (×1.5)";
        if (weight == 2.0)
            return "Doppelt (×2)";
        return "Gewicht (×"
                + BigDecimal.valueOf(weight).stripTrailingZeros().toPlainString() + ")";
    }

    @FXML
    private void saveMark() {
        Course course = courseSelect.getValue();
        String mark = markValue.getText();
        String name = examName.getText();
        Double weight = weightSelect.getValue();
        if (course != null && weight != null && markValid(mark)) {
            double markDouble = Double.parseDouble(mark);
            Mark m = App.getEditObject() instanceof Mark ? (Mark) App.getEditObject() : null;
            if (m != null) {
                m.setExam(name);
                m.setWeight(weight);
                m.setMark(markDouble);
                User user = App.getClient().saveMark(m, course.getId(), App.getUser().getId());
                if (App.updateUser(user) && dialog != null)
                    dialog.close();
            }
        } else {
            App.showError("Bitte wähle ein Fach und eine Gewichtung und gib eine gültige Note zwischen 1 und 6 ein.");
        }
    }

    private boolean markValid(String mark) {
        if (mark != null && !mark.isEmpty()) {
            try {
                double markDouble = Double.parseDouble(mark);
                if (markDouble >= 1 && markDouble <= 6)
                    return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }

        return false;
    }

    @FXML
    private void deleteMark() {
        Mark m = App.getEditObject() instanceof Mark ? (Mark) App.getEditObject() : null;
        if (m != null && m.getId() != null) {
            User user = App.getClient().deleteMark(m.getId(), App.getUser().getId());
            if (App.updateUser(user) && dialog != null)
                dialog.close();
        }
    }

}
