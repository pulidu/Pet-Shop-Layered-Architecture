package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.ReceivedDTO;
import com.example.pet_shop_01.model.ReceivedModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.SQLException;
import java.util.List;

public class ReceivedController {

    @FXML
    private TextField txtOrderId;
    @FXML
    private TextField txtCustomerId;
    @FXML
    private TextField txtIteamId;
    @FXML
    private TextField txtQuantity;
    @FXML
    private TextField txtTotalPrice;

    @FXML
    private TableView<ReceivedDTO> tblOrders;
    @FXML
    private TableColumn<ReceivedDTO, String> colOrderId;
    @FXML
    private TableColumn<ReceivedDTO, String> colCustomerId;
    @FXML
    private TableColumn<ReceivedDTO, String> colFlowerId;
    @FXML
    private TableColumn<ReceivedDTO, Integer> colQty;
    @FXML
    private TableColumn<ReceivedDTO, Double> colTotal;
    @FXML
    private TableColumn<ReceivedDTO, String> colDate;

    @FXML
    public void initialize() {
        colOrderId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getOrderId()));
        colCustomerId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCustomerId()));
        colFlowerId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getIteamId()));
        colQty.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getQuantity()).asObject());
        colTotal.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getTotalPrice()).asObject());
        colDate.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getOrderDate()));

        loadOrderId();
        loadOrders();
    }

    private void loadOrderId() {
        try {
            String id = ReceivedModel.generateOrderId();
            txtOrderId.setText(id);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to generate Order ID!").show();
        }
    }

    private void loadOrders() {
        try {
            List<ReceivedDTO> list = ReceivedModel.getAllOrders();
            ObservableList<ReceivedDTO> obList = FXCollections.observableArrayList(list);
            tblOrders.setItems(obList);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load orders!").show();
        }
    }

    @FXML
    private void onPlaceOrder() {
        String orderId = txtOrderId.getText();
        String customerId = txtCustomerId.getText();
        String itemId = txtIteamId.getText();
        int quantity;
        try {
            quantity = Integer.parseInt(txtQuantity.getText());
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Invalid quantity").show();
            return;
        }

        double totalPrice = calculatePrice(itemId, quantity);
        txtTotalPrice.setText(String.valueOf(totalPrice));

        ReceivedDTO dto = new ReceivedDTO(orderId, customerId, itemId, quantity, totalPrice, null);

        try {
            boolean isSaved = ReceivedModel.save(dto);
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Order placed!").show();
                clearFields();
                loadOrders();
                loadOrderId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Order failed!").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }
    }

    private double calculatePrice(String itemId, int quantity) {
        // You can add logic to fetch price from item table if required.
        return quantity * 100.0; // Assuming fixed price 100.0 per item
    }

    private void clearFields() {
        txtCustomerId.clear();
        txtIteamId.clear();
        txtQuantity.clear();
        txtTotalPrice.clear();
    }
}
