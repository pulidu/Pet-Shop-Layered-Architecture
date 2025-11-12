package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.db.DBConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterController {

    public Button registorButton;
    @FXML private TextField txtUserName;
    @FXML private PasswordField txtPassword;
    @FXML private PasswordField txtConfirmPassword;
    @FXML private TextField visiblePassword;
    @FXML private TextField visibleConfirmPassword;
    @FXML private CheckBox showPasswordCheckBox;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        // Bind visibility of password fields
        visiblePassword.managedProperty().bind(showPasswordCheckBox.selectedProperty());
        visiblePassword.visibleProperty().bind(showPasswordCheckBox.selectedProperty());
        txtPassword.managedProperty().bind(showPasswordCheckBox.selectedProperty().not());
        txtPassword.visibleProperty().bind(showPasswordCheckBox.selectedProperty().not());

        visibleConfirmPassword.managedProperty().bind(showPasswordCheckBox.selectedProperty());
        visibleConfirmPassword.visibleProperty().bind(showPasswordCheckBox.selectedProperty());
        txtConfirmPassword.managedProperty().bind(showPasswordCheckBox.selectedProperty().not());
        txtConfirmPassword.visibleProperty().bind(showPasswordCheckBox.selectedProperty().not());

        // Sync password fields
        visiblePassword.textProperty().bindBidirectional(txtPassword.textProperty());
        visibleConfirmPassword.textProperty().bindBidirectional(txtConfirmPassword.textProperty());
    }

    @FXML
    public void btnRegister(ActionEvent actionEvent) {
        String userName = txtUserName.getText();
        String password = txtPassword.getText();
        String confirmPassword = txtConfirmPassword.getText();

        if (userName.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Warning", "All fields are required");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert(Alert.AlertType.ERROR, "Error", "Passwords do not match.");
            txtPassword.clear();
            txtConfirmPassword.clear();
            return;
        }

        if (!validatePassword(password)) {
            showAlert(Alert.AlertType.ERROR, "Error", "Password must be at least 8 characters long and include uppercase, lowercase, digit, and special character.");
            txtPassword.clear();
            txtConfirmPassword.clear();
            return;
        }

        try {
            Connection connection = DBConnection.getConnection();
            if (connection == null) {
                showAlert(Alert.AlertType.ERROR, "Error", "Database connection failed.");
                return;
            }

            String checkSql = "SELECT * FROM user WHERE user_name = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkSql);
            checkStmt.setString(1, userName);
            if (checkStmt.executeQuery().next()) {
                showAlert(Alert.AlertType.ERROR, "Error", "Username already exists.");
                return;
            }

            String insertSql = "INSERT INTO user(user_name, password) VALUES (?, ?)";
            PreparedStatement insertStmt = connection.prepareStatement(insertSql);
            insertStmt.setString(1, userName);
            insertStmt.setString(2, password);

            int rowsInserted = insertStmt.executeUpdate();
            if (rowsInserted > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Registration successful!");
                txtUserName.clear();
                txtPassword.clear();
                txtConfirmPassword.clear();

                Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));
                Stage stage = (Stage) txtUserName.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Login");
                stage.centerOnScreen();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Registration failed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "An unexpected error occurred during registration.");
        }
    }

    @FXML
    public void btnBackToLogin(ActionEvent actionEvent) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));
            Stage stage = (Stage) txtUserName.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to load login page.");
        }
    }

    private boolean validatePassword(String password) {
        return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*#?&^+=])[A-Za-z\\d@$!%*#?&^+=]{8,}$");
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        try {
            alert.getDialogPane().getStylesheets().add(getClass().getResource("/styles/mgbox.css").toExternalForm());
            alert.getDialogPane().getStyleClass().add("dialog-pane");
        } catch (Exception ignored) {
            // CSS optional
        }
        alert.showAndWait();
    }

    public void togglePasswordVisibility(ActionEvent actionEvent) {
    }

    public void btnBack(ActionEvent actionEvent) {
        try{
            Parent root= FXMLLoader.load(getClass().getResource("/view/Login.fxml"));
            Stage stage = (Stage) txtUserName.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
        }catch(Exception e){
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to load login page.");
        }
    }
}
