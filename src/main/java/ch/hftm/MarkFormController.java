package ch.hftm;

import java.math.BigDecimal;
import java.util.List;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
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
                (observable, oldValue, newValue) -> updateCourseOptions(newValue, null)
        );
    }

    public void setFormData(
            List<Semester> semesters,
            Semester selectedSemester,
            Course selectedCourse,
            Mark mark
    ) {
        semesterSelect.getItems().setAll(semesters);
        weightSelect.getItems().setAll(WEIGHT_OPTIONS);
        semesterSelect.setValue(selectedSemester);
        updateCourseOptions(selectedSemester, selectedCourse);

        if (mark == null) {
            markValue.clear();
            examName.clear();
            weightSelect.setValue(1.0);
            return;
        }

        markValue.setText(String.format(java.util.Locale.ROOT, "%.2f", mark.getMark()));
        examName.setText(mark.getExam());
        weightSelect.setValue(mark.getWeight());
    }

    private void updateCourseOptions(Semester semester, Course preferredCourse) {
        courseSelect.setValue(null);
        courseSelect.getItems().clear();
        if (semester == null) {
            return;
        }

        courseSelect.getItems().setAll(semester.getCourses());
        if (preferredCourse != null) {
            Course matchingCourse = semester.getCourses().stream()
                    .filter(course -> course.getId() == preferredCourse.getId())
                    .findFirst()
                    .orElse(null);
            if (matchingCourse != null) {
                courseSelect.setValue(matchingCourse);
                return;
            }
        }
        courseSelect.getSelectionModel().selectFirst();
    }

    private static String formatWeight(double weight) {
        if (weight == 0.25) {
            return "Viertel (×0.25)";
        }
        if (weight == 0.33) {
            return "Drittel (×0.33)";
        }
        if (weight == 0.5) {
            return "Halb (×0.5)";
        }
        if (weight == 1.0) {
            return "Normal (×1)";
        }
        if (weight == 1.5) {
            return "Eineinhalb (×1.5)";
        }
        if (weight == 2.0) {
            return "Doppelt (×2)";
        }
        return "Gewicht (×"
                + BigDecimal.valueOf(weight).stripTrailingZeros().toPlainString() + ")";
    }
}
