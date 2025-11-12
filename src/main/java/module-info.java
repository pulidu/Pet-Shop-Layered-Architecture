module com.example.pet_shop_01 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires java.desktop;


    opens com.example.pet_shop_01 to javafx.fxml;
    opens com.example.pet_shop_01.controller to javafx.fxml;
    exports com.example.pet_shop_01;
}