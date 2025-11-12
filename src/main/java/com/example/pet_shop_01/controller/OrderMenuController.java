package com.example.pet_shop_01.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import javax.xml.xpath.XPath;
import java.io.IOException;

public class OrderMenuController {
    public AnchorPane lordPage;

    public void btnOrder(ActionEvent event) {
        loadOrder("/view/Reuest.fxml");
    }

    public void btnCustomer(ActionEvent event) {
        loadOrder("/view/Received.fxml");

    }
    private void loadOrder(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            lordPage.getChildren().clear();
            lordPage.getChildren().add(root);
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
