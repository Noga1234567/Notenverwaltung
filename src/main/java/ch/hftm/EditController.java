package ch.hftm;

import java.io.IOException;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.TreeEntry;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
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

    /* @FXML
    private void login() throws IOException {
        String username = usernameInput.getText();
        if (username == null || username.isEmpty()) {
            System.out.println("Benutzernamen leer");
        } else {
            User user = App.getClient().getUser(username);
            System.out.println(user);
            if (user != null) {
                System.out.println("User found: " + user.getUsername() + " with ID: " + user.getId());

                App.setUser(user);
                App.setSceneRoot("overview");

            } else {
                System.out.println("User not found.");
            }
        }
    } */
}
