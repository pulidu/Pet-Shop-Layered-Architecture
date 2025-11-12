package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.RequestDTO;
import com.example.pet_shop_01.model.RequestModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RequestController {

    @FXML private TextField txtOrderId;
    @FXML private TextField txtDateTime;
    @FXML private DatePicker datePickerDelivery;
    @FXML private ComboBox<String> cmbCategory;
    @FXML private TextField txtSupplierId;
    @FXML private TextField txtSupplierName;
    @FXML private TextField txtQty;

    @FXML
    public void initialize() {
        cmbCategory.getItems().addAll("Food", "Toys", "Medicine", "Grooming");

        txtDateTime.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        try {
            txtOrderId.setText(RequestModel.generateNextOrderId());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void onPlaceOrder(ActionEvent event) {
        try {
            String orderId = txtOrderId.getText();
            String orderDateTime = txtDateTime.getText();
            String deliveryDate = datePickerDelivery.getValue().toString();
            String category = cmbCategory.getValue();
            String supplierId = txtSupplierId.getText();
            String supplierName = txtSupplierName.getText();
            int qty = Integer.parseInt(txtQty.getText());

            RequestDTO dto = new RequestDTO(orderId, orderDateTime, deliveryDate, category, supplierId, supplierName, qty);

            boolean isSaved = RequestModel.placeOrder(dto);

            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Order Placed!").show();
                clearFields();
                txtOrderId.setText(RequestModel.generateNextOrderId());
                txtDateTime.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to place order!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
        }
    }

    @FXML
    public void onClearForm(ActionEvent event) {
        clearFields();
    }

    private void clearFields() {
        datePickerDelivery.setValue(LocalDate.now());
        cmbCategory.setValue(null);
        txtSupplierId.clear();
        txtSupplierName.clear();
        txtQty.clear();
    }

    @FXML
    public void onCategorySelected(ActionEvent event) {
        // Optional: Filter suppliers by category
    }

    @FXML
    public void onSearchSupplier(javafx.scene.input.KeyEvent keyEvent) {
        // Optional: Add live search logic here
    }
}
