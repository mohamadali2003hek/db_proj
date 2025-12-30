module com.example.portmanagementsystem {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.portmanagementsystem.controller to javafx.fxml;
    opens com.example.portmanagementsystem.model to javafx.base;

   exports com.example.portmanagementsystem;
}