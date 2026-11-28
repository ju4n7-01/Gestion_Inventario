module com.example.proyecto_inventario {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.proyecto_inventario to javafx.fxml;
    exports com.example.proyecto_inventario;
}