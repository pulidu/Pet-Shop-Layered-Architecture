package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.model.LoginModel;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LoginController {



    @FXML
    private Button loginbutton;

    @FXML
    private Label loginmessagelable;

    @FXML
    private Button creatYourAccountButton;

    @FXML
    private TextField usernametextfield;

    @FXML
    private PasswordField passwordtextfield;

    @FXML
    private Button cancelbutton;

    @FXML
    private Label lblSetTime;

    @FXML
    private Label lblSetDate;

    @FXML
    public void initialize() {
        startClock();
    }

    private void startClock() {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        Timeline clock = new Timeline(
                new KeyFrame(Duration.ZERO, e -> {
                    lblSetTime.setText("Time: " + LocalTime.now().format(timeFormatter));
                    lblSetDate.setText("Date: " + LocalDate.now().format(dateFormatter));
                }),
                new KeyFrame(Duration.seconds(1))
        );
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();
    }

    @FXML
    public void handlelogin(ActionEvent actionEvent) {
        String username = usernametextfield.getText();
        String password = passwordtextfield.getText();

        if (!username.isEmpty() && !password.isEmpty()) {
            boolean isValid = LoginModel.validatelogin(username, password);

            if (isValid) {
                loadMenuForm(username);
            } else {
                showError("Invalid username or password");
                usernametextfield.clear();
                passwordtextfield.clear();
            }
        } else {
            showError("Please enter username and password");
            usernametextfield.clear();
            passwordtextfield.clear();
        }
    }

    @FXML
    public void handlecancel(ActionEvent actionEvent) {
        Stage stage = (Stage) cancelbutton.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void handleRegister(ActionEvent actionEvent) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Register.fxml"));
            Stage stage = (Stage) loginbutton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Register");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Unable to open registration form");
        }
    }

    private void showError(String message) {
        loginmessagelable.setText(message);
        loginmessagelable.setStyle("-fx-text-fill: red;");
    }

    private void loadMenuForm(String username) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Menu.fxml"));
            Parent root = loader.load();
            MenuController controller = loader.getController();
            controller.setUsername(username);
            Stage stage = (Stage) loginbutton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.setTitle("Dashboard");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Unable to load menu");
        }
    }
}
