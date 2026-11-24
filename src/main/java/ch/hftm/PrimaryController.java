package ch.hftm;

import java.io.IOException;

import ch.hftm.data.User;
import javafx.fxml.FXML;
 

public class PrimaryController {
    

    @FXML
    private void switchToSecondary() throws IOException {
        User user = App.getClient().getUser("olive");
      //  App.setSceneRoot("secondary");
      System.out.println(user);
      if (user != null) {
          System.out.println("User found: " + user.getUsername() + " with ID: " + user.getId());
      } else {
          System.out.println("User not found.");
      }
    }
}
