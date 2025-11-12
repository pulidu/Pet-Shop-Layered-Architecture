package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.CustomerDTO;
import com.example.pet_shop_01.model.CustomerModel;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerController {
    public Button btnSearch;
    public Button btnAdd;
    public Button btnSave;
    @FXML private TextField txtName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtPhone;
    @FXML private TextField txtAddress;
    @FXML private TextField txtNIC;
    @FXML private TextField txtSearch;
    @FXML private TableView<CustomerDTO> tblCustomer;
    @FXML private TableColumn<CustomerDTO, String> colId;
    @FXML private TableColumn<CustomerDTO, String> colName;
    @FXML private TableColumn<CustomerDTO, String> colEmail;
    @FXML private TableColumn<CustomerDTO, String> colPhone;
    @FXML private TableColumn<CustomerDTO, String> colAddress;
    @FXML private TableColumn<CustomerDTO, String> colNIC;
    @FXML private TableColumn<CustomerDTO, String> colDateCreated;

    private ObservableList<CustomerDTO> customerList = FXCollections.observableArrayList();

    public void initialize() {
        colId.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getId()));
        colName.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));
        colEmail.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));
        colPhone.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhone()));
        colAddress.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAddress()));
        colNIC.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNic()));
        colDateCreated.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getDateCreated().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
        );

        loadCustomers();

        tblCustomer.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) setFields(newVal);
        });

        txtSearch.setOnKeyReleased(this::searchCustomer);
    }

    private void loadCustomers() {
        try {
            List<CustomerDTO> customers = CustomerModel.getAllCustomers();
            customerList = FXCollections.observableArrayList(customers);
            tblCustomer.setItems(customerList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void setFields(CustomerDTO customer) {
        txtName.setText(customer.getName());
        txtEmail.setText(customer.getEmail());
        txtPhone.setText(customer.getPhone());
        txtAddress.setText(customer.getAddress());
        txtNIC.setText(customer.getNic());
    }

    @FXML
    private void searchCustomer(KeyEvent event) {
        String searchText = txtSearch.getText().toLowerCase();
        ObservableList<CustomerDTO> filteredList = customerList.stream()
                .filter(customer -> customer.getId().toLowerCase().contains(searchText) ||
                        customer.getName().toLowerCase().contains(searchText) ||
                        customer.getEmail().toLowerCase().contains(searchText) ||
                        customer.getNic().toLowerCase().contains(searchText))
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
        tblCustomer.setItems(filteredList);
    }

    @FXML
    private void saveCustomer() {
        if (!isValidInput()) return;

        try {
            CustomerDTO customer = new CustomerDTO(
                    txtName.getText(),
                    txtEmail.getText(),
                    txtPhone.getText(),
                    txtAddress.getText(),
                    txtNIC.getText()
            );
            if (CustomerModel.saveCustomer(customer)) {
                loadCustomers();
                clearForm();
                showAlert("Customer Saved!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error Saving Customer!");
        }
    }

    @FXML
    private void updateCustomer() {
        if (!isValidInput()) return;

        CustomerDTO selected = tblCustomer.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setName(txtName.getText());
            selected.setEmail(txtEmail.getText());
            selected.setPhone(txtPhone.getText());
            selected.setAddress(txtAddress.getText());
            selected.setNic(txtNIC.getText());

            try {
                if (CustomerModel.updateCustomer(selected)) {
                    loadCustomers();
                    clearForm();
                    showAlert("Customer Updated!");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                showAlert("Error Updating Customer!");
            }
        }
    }

    @FXML
    private void deleteCustomer() {
        CustomerDTO selected = tblCustomer.getSelectionModel().getSelectedItem();
        if (selected != null) {
            // ✅ Confirmation dialog before deletion
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirm Delete");
            confirm.setHeaderText("Are you sure you want to delete this customer?");
            confirm.setContentText("ID: " + selected.getId() + "\nName: " + selected.getName());

            confirm.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    try {
                        if (CustomerModel.deleteCustomer(selected.getId())) {
                            loadCustomers();
                            clearForm();
                            showAlert("Customer Deleted!");
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                        showAlert("Error Deleting Customer!");
                    }
                }
            });
        } else {
            showAlert("Please select a customer to delete.");
        }
    }

    @FXML
    private void clearForm() {
        txtName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
        txtNIC.clear();
        tblCustomer.getSelectionModel().clearSelection();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.showAndWait();
    }

    public void resetCustomer(ActionEvent actionEvent) {
        clearForm();
    }

    @FXML
    private void addPet(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/Pet.fxml"));
            Parent petRoot = fxmlLoader.load();

            Stage stage = new Stage();
            stage.setTitle("Pet Management");
            stage.setScene(new Scene(petRoot));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ✅ Input Validation Method
    private boolean isValidInput() {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String address = txtAddress.getText().trim();
        String nic = txtNIC.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty() || nic.isEmpty()) {
            showAlert("All fields are required!");
            return false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            showAlert("Invalid email format!");
            return false;
        }

        if (!phone.matches("^\\d{10}$")) {
            showAlert("Phone number must be 10 digits!");
            return false;
        }

        if (!nic.matches("^(\\d{9}[vVxX]|\\d{12})$")) {
            showAlert("Invalid NIC format!");
            return false;
        }

        return true;
    }
}
