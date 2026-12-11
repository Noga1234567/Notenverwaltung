package ch.hftm;

import java.io.IOException;

import ch.hftm.data.EditObject;
import ch.hftm.data.User;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class App extends Application {

    public static final String SERVER_ERROR = "Keine Verbindung zum Server. Bitte starte den Server und danach die App neu.";
    public static final String VIEW_ERROR = "Die Ansicht konnte nicht aktualisiert werden.";

    private static Scene scene;
    private static MarkManagementClient client;

    private static User user;

    private static EditObject editObject;

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws IOException {
        try {
            client = new MarkManagementClient("localhost", 1234);
        } catch (IOException e) {
            System.out.println("Could not connect to the server: " + e.getMessage());
            showError(SERVER_ERROR);
        }
        scene = new Scene(loadFXML("login"), 640, 768);
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() throws Exception {
        if (client != null)
            client.close();
        super.stop();
    }

    static void setSceneRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    static void setSemesterScene(int semesterId) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/semester.fxml"));
        Parent root = loader.load();
        SemesterController controller = loader.getController();
        controller.setSemesterId(semesterId);
        scene.setRoot(root);
    }

    static void setCourseScene(int courseId) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/course.fxml"));
        Parent root = loader.load();
        CourseController controller = loader.getController();
        controller.setCourseId(courseId);
        scene.setRoot(root);
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static MarkManagementClient getClient() {
        return client;
    }

    public static User getUser() {
        return user;
    }

    public static void setUser(User user) {
        App.user = user;
    }

    public static boolean updateUser(User updatedUser) {
        if (updatedUser == null) {
            showError("Die Änderung konnte nicht gespeichert werden. Bitte versuche es erneut.");
            return false;
        }
        user = updatedUser;
        return true;
    }

    public static EditObject getEditObject() {
        return editObject;
    }

    public static void setEditObject(EditObject editObject) {
        App.editObject = editObject;
    }

    public static void showError(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Fehler");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
