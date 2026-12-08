module ch.hftm {
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;
    requires java.desktop;

    opens ch.hftm to javafx.fxml;
    exports ch.hftm;
    exports ch.hftm.data;
}
