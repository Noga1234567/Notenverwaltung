package ch.hftm;

import java.io.IOException;

import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;

public class LoginController {

    @FXML
    private TextField usernameInput;

    @FXML
    public void initialize() {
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
                App.setSceneRoot("overview");

            } else {
                System.out.println("User not found.");
            }
        }
    }
}
