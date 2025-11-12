package com.example.pet_shop_01.controller;

import com.example.pet_shop_01.dto.AppointmentDTO;
import com.example.pet_shop_01.model.AppointmentModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.util.function.Predicate;

public class AppointmentController {

    @FXML private Button btnSaveAppointment;
    @FXML private Button btnDeleteAppointment;
    @FXML private Button btnUpdateAppointment;
    @FXML private Button btnResetAppointment;

    @FXML private TextField txtAppointmentID;
    @FXML private TextField txtCustomerID;
    @FXML private TextField txtPetID;
    @FXML private TextField txtCategory;
    @FXML private TextField txtTime;
    @FXML private TextField txtSearch;

    @FXML private DatePicker datePicker;

    @FXML private TableView<AppointmentDTO> tblAppointment;
    @FXML private TableColumn<AppointmentDTO, String> appIdCol;
    @FXML private TableColumn<AppointmentDTO, String> custIdCol;
    @FXML private TableColumn<AppointmentDTO, String> petIdCol;
    @FXML private TableColumn<AppointmentDTO, String> categoryCol;
    @FXML private TableColumn<AppointmentDTO, String> timeCol;
    @FXML private TableColumn<AppointmentDTO, String> dateCol;

    private ObservableList<AppointmentDTO> appointmentList;
    private FilteredList<AppointmentDTO> filteredData;

    @FXML
    public void initialize() {
        appIdCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAppointmentId()));
        custIdCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCustomerId()));
        petIdCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPetId()));
        categoryCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCategory()));
        timeCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTime()));
        dateCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDate()));

        loadAllAppointments();
        generateNextId();

        tblAppointment.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) fillFields(newSel);
        });

        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(createPredicate(newValue));
        });
    }

    private Predicate<AppointmentDTO> createPredicate(String searchText) {
        return appointment -> {
            if (searchText == null || searchText.isEmpty()) return true;
            String lower = searchText.toLowerCase();
            return appointment.getAppointmentId().toLowerCase().contains(lower)
                    || appointment.getCustomerId().toLowerCase().contains(lower)
                    || appointment.getPetId().toLowerCase().contains(lower);
        };
    }

    private void loadAllAppointments() {
        try {
            appointmentList = FXCollections.observableArrayList(AppointmentModel.getAll());
            filteredData = new FilteredList<>(appointmentList, p -> true);
            tblAppointment.setItems(filteredData);
        } catch (SQLException e) {
            showAlert("Failed to load appointments.");
            e.printStackTrace();
        }
    }

    @FXML
    private void saveAppointment() {
        if (!validateFields()) return;

        try {
            AppointmentDTO dto = getAppointmentFromFields();
            if (AppointmentModel.save(dto)) {
                showAlert("Appointment saved!");
                loadAllAppointments();
                resetFields();
                generateNextId();
            } else {
                showAlert("Failed to save appointment.");
            }
        } catch (SQLException e) {
            showAlert("Error saving appointment: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void updateAppointment() {
        if (!validateFields()) return;

        try {
            AppointmentDTO dto = getAppointmentFromFields();
            if (AppointmentModel.update(dto)) {
                showAlert("Appointment updated!");
                loadAllAppointments();
                resetFields();
                generateNextId();
            } else {
                showAlert("Failed to update appointment.");
            }
        } catch (SQLException e) {
            showAlert("Error updating appointment: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void deleteAppointment() {
        String id = txtAppointmentID.getText();
        if (id.isEmpty()) {
            showError("Please enter Appointment ID to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Confirmation");
        confirm.setHeaderText("Are you sure you want to delete this appointment?");
        confirm.setContentText("Appointment ID: " + id);

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    if (AppointmentModel.delete(id)) {
                        showAlert("Appointment deleted!");
                        loadAllAppointments();
                        resetFields();
                        generateNextId();
                    } else {
                        showAlert("Failed to delete appointment.");
                    }
                } catch (SQLException e) {
                    showAlert("Error deleting appointment: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }

    @FXML
    private void resetFields() {
        txtAppointmentID.clear();
        txtCustomerID.clear();
        txtPetID.clear();
        txtCategory.clear();
        txtTime.clear();
        txtSearch.clear();
        datePicker.setValue(null);
        generateNextId();
        if (filteredData != null) filteredData.setPredicate(p -> true);
    }

    private AppointmentDTO getAppointmentFromFields() {
        return new AppointmentDTO(
                txtAppointmentID.getText(),
                txtCustomerID.getText(),
                txtPetID.getText(),
                txtCategory.getText(),
                txtTime.getText(),
                datePicker.getValue() != null ? datePicker.getValue().toString() : null
        );
    }

    private void fillFields(AppointmentDTO dto) {
        txtAppointmentID.setText(dto.getAppointmentId());
        txtCustomerID.setText(dto.getCustomerId());
        txtPetID.setText(dto.getPetId());
        txtCategory.setText(dto.getCategory());
        txtTime.setText(dto.getTime());
        if (dto.getDate() != null && !dto.getDate().isEmpty()) {
            datePicker.setValue(java.time.LocalDate.parse(dto.getDate()));
        } else {
            datePicker.setValue(null);
        }
    }

    private boolean validateFields() {
        if (txtCustomerID.getText().isEmpty()) {
            showError("Customer ID is required.");
            return false;
        }
        if (txtPetID.getText().isEmpty()) {
            showError("Pet ID is required.");
            return false;
        }
        if (txtCategory.getText().isEmpty()) {
            showError("Category is required.");
            return false;
        }
        if (txtTime.getText().isEmpty()) {
            showError("Time is required.");
            return false;
        }
        if (datePicker.getValue() == null) {
            showError("Date is required.");
            return false;
        }
        return true;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Appointment Info");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validation Error");
        alert.setHeaderText("Invalid Input");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void generateNextId() {
        try {
            String nextId = AppointmentModel.generateNextId();
            txtAppointmentID.setText(nextId);
        } catch (SQLException e) {
            showAlert("Failed to generate next Appointment ID.");
            e.printStackTrace();
        }
    }

    @FXML
    public void searchAppointment(ActionEvent event) {
        String searchText = txtSearch.getText();
        if (filteredData != null) {
            filteredData.setPredicate(createPredicate(searchText));
        }
    }
}
