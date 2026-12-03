package ch.hftm;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.util.StringConverter;

public class SemesterFormController {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu", Locale.ROOT);

    private static final StringConverter<LocalDate> DATE_CONVERTER = new StringConverter<>() {
        @Override
        public String toString(LocalDate date) {
            return date == null ? "" : DATE_FORMAT.format(date);
        }

        @Override
        public LocalDate fromString(String value) {
            return value == null || value.isBlank()
                    ? null
                    : LocalDate.parse(value, DATE_FORMAT);
        }
    };

    @FXML
    private DatePicker startDate;

    @FXML
    private DatePicker endDate;

    @FXML
    public void initialize() {
        int year = LocalDate.now().getYear();
        startDate.setValue(LocalDate.of(year, Month.AUGUST, 1));
        endDate.setValue(LocalDate.of(year + 1, Month.JULY, 31));
        startDate.setConverter(DATE_CONVERTER);
        endDate.setConverter(DATE_CONVERTER);
        startDate.getEditor().getStyleClass().add("login-input");
        endDate.getEditor().getStyleClass().add("login-input");
    }
}
