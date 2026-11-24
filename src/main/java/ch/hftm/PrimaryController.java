package ch.hftm;

import java.io.IOException;

import ch.hftm.data.User;
import javafx.fxml.FXML;
 

public class PrimaryController {
    

    @FXML
    private void switchToSecondary() throws IOException {
        User user = App.getClient().getUser("noa");
      //  App.setSceneRoot("secondary");
      System.out.println(user);
    }
}
