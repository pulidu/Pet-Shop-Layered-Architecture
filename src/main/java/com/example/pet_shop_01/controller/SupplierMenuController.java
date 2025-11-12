package com.example.pet_shop_01.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class



SupplierMenuController {
    public AnchorPane mainContentPane;

    public void btnAdd(ActionEvent event) {
        loadPage("/view/SupplierPage.fxml");
    }

    public void btnHome(ActionEvent event) {
        loadPage("/view/Dashboard.fxml"); // Update if your actual home FXML file has a different name
    }

    public void btnSalary(ActionEvent event) {
        loadPage("/view/SupplierSalaryPage.fxml"); // Update this path as per your actual salary page FXML
    }

    private void loadPage(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            mainContentPane.getChildren().clear();
            mainContentPane.getChildren().add(root);
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
