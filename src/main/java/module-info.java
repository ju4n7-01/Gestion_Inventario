module com.example.proyecto_inventario {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.proyecto_inventario to javafx.fxml;
    opens com.example.proyecto_inventario.controller to javafx.fxml;
    opens com.example.proyecto_inventario.model to javafx.base;

    exports com.example.proyecto_inventario;



}