package com.example.pet_shop_01.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EmployeePageController implements Initializable {

    public AnchorPane lordPage;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadPage("/view/EmployeePageAdd.fxml");

    }

    @FXML
    void btnAdd(ActionEvent event) {
        loadPage("/view/EmployeePageAdd.fxml");

    }

    @FXML
    void btnHome(ActionEvent event) {
        loadPage("/view/EmployeePageHome.fxml");

    }

    @FXML
    void btnSalary(ActionEvent event) {
      loadPage("/view/EmployeePageSalary.fxml");

    }

    private void loadPage(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
           lordPage.getChildren().clear();
            lordPage.getChildren().add(root);
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
        } catch (IOException e) {
            e.printStackTrace();
            // Optionally show an alert dialog for users here
        }
    }

}