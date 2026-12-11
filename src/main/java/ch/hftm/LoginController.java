package ch.hftm;

import java.io.IOException;

import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;

public class LoginController {

    @FXML
    private TextField usernameInput;

    @FXML
    public void initialize() {
        loadFont("/fonts/DynaPuff-Bold.ttf");
        loadFont("/fonts/OpenSans-SemiBold.ttf");
        loadFont("/fonts/FontAwesome6Free-Solid.ttf");

        usernameInput.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) {
                try {
                    login();
                } catch (IOException ex) {
                    System.out.println("Could not load home view: " + ex.getMessage());
                    App.showError(App.VIEW_ERROR);
                }
            }
        });
    }

    private static void loadFont(String resource) {
        try (var stream = LoginController.class.getResourceAsStream(resource)) {
            if (stream == null || Font.loadFont(stream, 16) == null) {
                throw new IllegalStateException("Unable to load font resource: " + resource);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load font resource: " + resource, e);
        }
    }

    @FXML
    private void login() throws IOException {
        String username = usernameInput.getText();
        if (username == null || username.isEmpty()) {
            App.showError("Bitte gib einen Benutzernamen ein.");
        } else if (App.getClient() == null) {
            App.showError(App.SERVER_ERROR);
        } else {
            User user = App.getClient().getUser(username);
            if (user != null) {
                System.out.println("User found: " + user.getUsername() + " with ID: " + user.getId());

                App.setUser(user);
                App.setSceneRoot("home");

            } else {
                App.showError("Die Anmeldung ist fehlgeschlagen. Bitte versuche es erneut.");
            }
        }
    }
}
