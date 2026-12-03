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
                    ex.printStackTrace();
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
            System.out.println("Benutzernamen leer");
        } else {
            User user = App.getClient().getUser(username);
            System.out.println(user);
            if (user != null) {
                System.out.println("User found: " + user.getUsername() + " with ID: " + user.getId());

                App.setUser(user);
                App.setSceneRoot("home");

            } else {
                System.out.println("User not found.");
            }
        }
    }
}
