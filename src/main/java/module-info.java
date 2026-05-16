module org.example.mindstep {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;


    requires mysql.connector.j;  // Para MySQL Connector 8.x
    // Si usas el conector antiguo, cambia a: requires mysql.connector.java;
    //requires org.mindrot.jbcrypt; // Para BCrypt

    opens com.mindstep to javafx.fxml;
    opens com.mindstep.controller to javafx.fxml;
    opens com.mindstep.model to javafx.base;
    exports com.mindstep;
}