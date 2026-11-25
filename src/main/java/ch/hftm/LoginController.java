package ch.hftm;

import java.io.IOException;

import ch.hftm.data.User;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameInput;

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
            } else {
                System.out.println("User not found.");
            }
        }
    }
}
