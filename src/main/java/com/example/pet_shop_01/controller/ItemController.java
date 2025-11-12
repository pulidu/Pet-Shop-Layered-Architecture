package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.ItemDTO;
import com.example.pet_shop_01.model.ItemModel;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.sql.SQLException;
import java.util.function.Predicate;

public class ItemController {

    @FXML
    private TextField txtPetId, txtPetName, txtQty, txtUnitPrice, txtSearch;

    @FXML
    private TableView<ItemDTO> tblStock;

    @FXML
    private TableColumn<ItemDTO, String> colPetId, colPetName, colCreatedAt;

    @FXML
    private TableColumn<ItemDTO, Integer> colQty;

    @FXML
    private TableColumn<ItemDTO, Double> colUnitPrice;

    private final ItemModel itemModel = new ItemModel();
    private ObservableList<ItemDTO> itemList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colPetId.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getItemId()));
        colPetName.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getItemName()));
        colQty.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getQuantity()).asObject());
        colUnitPrice.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().getPrice()).asObject());
        colCreatedAt.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCreatedAt()));

        loadTableData();
        generateNewItemId();

        // Add row click event to populate fields
        tblStock.setOnMouseClicked(this::onTableRowClick);
    }

    private void loadTableData() {
        try {
            itemList.clear();
            itemList.addAll(itemModel.getAllItems());
            tblStock.setItems(itemList);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    private void generateNewItemId() {
        try {
            txtPetId.setText(itemModel.generateNextItemId());
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "ID Error", e.getMessage());
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        if (!validateInput()) return;

        ItemDTO item = new ItemDTO(
                txtPetId.getText(),
                txtPetName.getText(),
                Integer.parseInt(txtQty.getText()),
                Double.parseDouble(txtUnitPrice.getText()),
                null
        );

        try {
            if (itemModel.saveItem(item)) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Item saved successfully.");
                clearFields();
                loadTableData();
                generateNewItemId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Save Failed", "Could not save item.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        if (!validateInput()) return;

        ItemDTO item = new ItemDTO(
                txtPetId.getText(),
                txtPetName.getText(),
                Integer.parseInt(txtQty.getText()),
                Double.parseDouble(txtUnitPrice.getText()),
                null
        );

        try {
            if (itemModel.updateItem(item)) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Item updated successfully.");
                clearFields();
                loadTableData();
                generateNewItemId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Update Failed", "Could not update item.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String id = txtPetId.getText();
        if (id.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Select an item to delete.");
            return;
        }

        try {
            if (itemModel.deleteItem(id)) {
                showAlert(Alert.AlertType.INFORMATION, "Deleted", "Item deleted successfully.");
                clearFields();
                loadTableData();
                generateNewItemId();
            } else {
                showAlert(Alert.AlertType.ERROR, "Delete Failed", "Item not found.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearFields();
        generateNewItemId();
    }

    private void clearFields() {
        txtPetName.clear();
        txtQty.clear();
        txtUnitPrice.clear();
        txtSearch.clear();
        tblStock.getSelectionModel().clearSelection();
    }

    private boolean validateInput() {
        if (txtPetId.getText().isEmpty() || txtPetName.getText().isEmpty()
                || txtQty.getText().isEmpty() || txtUnitPrice.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill in all fields.");
            return false;
        }

        try {
            Integer.parseInt(txtQty.getText());
            Double.parseDouble(txtUnitPrice.getText());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Quantity and Price must be numeric.");
            return false;
        }
        return true;
    }

    @FXML
    void searchOnKeyReleased(KeyEvent event) {
        FilteredList<ItemDTO> filteredData = new FilteredList<>(itemList, e -> true);

        filteredData.setPredicate((Predicate<ItemDTO>) item -> {
            if (txtSearch.getText() == null || txtSearch.getText().isEmpty()) return true;
            String filter = txtSearch.getText().toLowerCase();
            return item.getItemId().toLowerCase().contains(filter)
                    || item.getItemName().toLowerCase().contains(filter);
        });

        SortedList<ItemDTO> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tblStock.comparatorProperty());
        tblStock.setItems(sortedData);
    }

    private void onTableRowClick(MouseEvent event) {
        ItemDTO selected = tblStock.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtPetId.setText(selected.getItemId());
            txtPetName.setText(selected.getItemName());
            txtQty.setText(String.valueOf(selected.getQuantity()));
            txtUnitPrice.setText(String.valueOf(selected.getPrice()));
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
