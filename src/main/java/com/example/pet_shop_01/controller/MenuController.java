package com.example.pet_shop_01.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MenuController {
    public Button logoutButton;
    public AnchorPane ancMainContainer;

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label lblSetTime;  // Add this in your FXML with fx:id="lblSetTime"

    @FXML
    private Label lblSetDate;  // Add this in your FXML with fx:id="lblSetDate"

    @FXML
    public void initialize() {
        navigateTo("/view/Customer.fxml");
        startClock();  // Start the live clock when controller initializes
    }

    public void setUsername(String username) {
        welcomeLabel.setText("Welcome, " + username + "!");
    }

    private void navigateTo(String Path) {
        try {
            AnchorPane view = FXMLLoader.load(getClass().getResource(Path));
            ancMainContainer.getChildren().clear();
            ancMainContainer.getChildren().add(view);

            view.prefWidthProperty().bind(ancMainContainer.widthProperty());
            view.prefHeightProperty().bind(ancMainContainer.heightProperty());
        } catch (IOException e) {
            showError(e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void btngoCustomerpageonaction(ActionEvent actionEvent) {
        navigateTo("/view/Customer.fxml");
    }

    @FXML
    public void btngoAppoinmentpageonaction(ActionEvent actionEvent) {
        navigateTo("/view/Appoinment.fxml");
    }

    @FXML
    public void btngoEmployeepageonaction(ActionEvent actionEvent) {
        navigateTo("/view/EmployeePage.fxml");
    }

    public void btngoMedicatepageonaction(ActionEvent actionEvent) {
        navigateTo("/view/Treatment.fxml");
    }

    public void btngoPrescriptionpageonaction(ActionEvent actionEvent) { navigateTo("/view/Prescription.fxml");
        // Add navigation code here
    }

    public void btngoInventrypageonaction(ActionEvent actionEvent) { navigateTo("/view/Inventory.fxml");
        // Add navigation code here
    }

    public void btngoSupplierpageonaction(ActionEvent actionEvent) { navigateTo("/view/SupplierPageAdd.fxml");

    }

    public void btngoOrderpageonaction(ActionEvent event) { navigateTo("/view/OrderMenu.fxml");;
    }

    public void btngoPaymentpageonaction(ActionEvent actionEvent) {
        // Add navigation code here
    }

    @FXML
    public void handleLogout(ActionEvent event) {
        try {
            Parent loginView = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));
            Scene scene = new Scene(loginView);

            Stage stage = (Stage) ancMainContainer.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            showError(e.getMessage());
            e.printStackTrace();
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Page Not Found!");
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Your clock method added here
    private void startClock() {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        Timeline clock = new Timeline(
                new KeyFrame(Duration.ZERO, e -> {
                    LocalTime currentTime = LocalTime.now();
                    lblSetTime.setText("Time: " + currentTime.format(timeFormatter));
                    lblSetDate.setText("Date: " + java.time.LocalDate.now().format(dateFormatter));
                }),
                new KeyFrame(Duration.seconds(1))
        );
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();
    }


}
