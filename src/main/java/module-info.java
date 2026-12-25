module com.example.db_pro {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;
    requires java.sql;

    opens com.example.db_pro to javafx.fxml;
    exports com.example.db_pro;
}