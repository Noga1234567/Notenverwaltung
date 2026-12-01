package ch.hftm;
import ch.hftm.MarkManagementServer.UpdateMarkResult;

import java.io.IOException;
import java.util.Optional;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.TreeEntry;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.GridPane;

public class EditController {

    //Semester
    @FXML
    private GridPane gridSemester;

    @FXML
    private TextField semesterName;

    //Course
    @FXML
    private GridPane gridCourse;

    @FXML
    private TextField courseNumber;

    @FXML
    private TextField courseName;

    //Mark
    @FXML
    private GridPane gridMark;

    @FXML
    private TextField markExam;

    @FXML
    private TextField markMark;

    @FXML
    private TextField markWeight;

    @FXML
    public void initialize() {
        gridSemester.managedProperty().bind(gridSemester.visibleProperty());
        gridCourse.managedProperty().bind(gridCourse.visibleProperty());
        gridMark.managedProperty().bind(gridMark.visibleProperty());


        TreeEntry editObject = App.getEditObject();
        if (editObject != null) {
            if (editObject instanceof Semester) {
                gridSemester.setVisible(true);
                semesterName.setText(((Semester) editObject).getName());
            } else if (editObject instanceof Course) {
                gridCourse.setVisible(true);
                courseNumber.setText(((Course) editObject).getNumber());
                courseName.setText(((Course) editObject).getName());
            } else if (editObject instanceof Mark) {
                gridMark.setVisible(true);
                markExam.setText(((Mark) editObject).getExam());
                markMark.setText(((Mark) editObject).getMark()+"");
                markWeight.setText(((Mark) editObject).getWeight()+"");
            }
        } else {
            try {
                App.setSceneRoot("overview");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void onCancel() throws IOException {
        App.setSceneRoot("overview");
    }

    @FXML
    private void onDelete() {
        TreeEntry editObject = App.getEditObject();
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Delete " + editObject.getType());
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to delete the " + editObject.getTypeAndTitle() + "?");

        Optional<ButtonType> answer = alert.showAndWait();
        if (answer.isPresent() && answer.get() == ButtonType.OK) {
            //TODO Löschen
        }
    }

    @FXML
    private void onSave() throws IOException {
        if (!(App.getEditObject() instanceof Mark selectedMark)) {
            showError("Das Speichern ist derzeit nur für Noten verfügbar.");
            return;
        }

        double mark;
        double weight;

        try {
            mark = Double.parseDouble(markMark.getText().trim().replace(',', '.'));
            weight = Double.parseDouble(markWeight.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            showError("Bitte gib für Note und Gewichtung eine Zahl ein.");
            return;
        }

        UpdateMarkResult result;
        try {
            result = App.getClient().updateMark(
                    selectedMark.getId(), markExam.getText(), mark, weight
            );
        } catch (IOException | ClassNotFoundException e) {
            showError("Die Kommunikation mit dem Server ist fehlgeschlagen.");
            return;
        }

        if (result.error() != null) {
            showError(result.error());
            return;
        }

        App.setUser(result.user());
        onCancel();
    }

    private void showError(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
