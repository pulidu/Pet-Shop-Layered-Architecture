package com.example.pet_shop_01.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class InventoryController {
    public AnchorPane lordPage;

    public void btnHome(ActionEvent event) {
        loadPage("/view/Item.fxml");
    }

    public void btnAdd(ActionEvent event) {
    }

    public void btnSalary(ActionEvent event) {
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

        }
    }
}








