package ch.hftm;

import java.io.IOException;

import ch.hftm.data.TreeEntry;
import ch.hftm.data.User;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static  MarkManagementClient client;

    private static User user;

    private static TreeEntry editObject;

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws IOException {        
        try {
            client = new MarkManagementClient("localhost", 1234);
        } catch (IOException e) {
            System.out.println("Fehler beim Verbinden mit dem Server: " + e.getMessage());
        }
        scene = new Scene(loadFXML("login"), 640, 480);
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

    public static TreeEntry getEditObject() {
        return editObject;
    }

    public static void setEditObject(TreeEntry editObject) {
        App.editObject = editObject;
    }

}

