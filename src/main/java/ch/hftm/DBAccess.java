package ch.hftm;

import ch.hftm.data.User;
import ch.hftm.data.Mark;

public class DBAccess {
    

    public static User saveMark(User user, Mark mark) {
        // note speichern

        return reload(user);
    }


    public static User reload(User user) {
        // benutzer mit allen Noten aus der Datenbank laden

        return user;
    }

}
