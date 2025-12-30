package com.example.portmanagementsystem.controller;

import com.example.portmanagementsystem.dao.ArrivalDAO;
import com.example.portmanagementsystem.dao.ShipDAO;
import com.example.portmanagementsystem.model.Arrival;
import com.example.portmanagementsystem.model.Ship;
import com.example.portmanagementsystem.util.MessageUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ArrivalController {

    @FXML private TextField arrivalRefField;
    @FXML private ComboBox<Ship> shipComboBox;
    @FXML private DatePicker arrivalDatePicker;

    @FXML private TableView<Arrival> arrivalTable;
    @FXML private TableColumn<Arrival, String> refCol;
    @FXML private TableColumn<Arrival, String> shipCol;
    @FXML private TableColumn<Arrival, LocalDate> arrivalDateCol;

    private final ObservableList<Arrival> arrivalList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        refCol.setCellValueFactory(new PropertyValueFactory<>("ref"));
        shipCol.setCellValueFactory(new PropertyValueFactory<>("shipImo"));
        arrivalDateCol.setCellValueFactory(new PropertyValueFactory<>("arrivalDate"));

        shipComboBox.setItems(FXCollections.observableArrayList(ShipDAO.getAllShips()));
        arrivalDatePicker.setValue(LocalDate.now());

        loadArrivals();
    }

    @FXML
    public void addArrival() {
        Ship ship = shipComboBox.getValue();

        if (ship == null) {
            MessageUtil.error("اختر سفينة");
            return;
        }

        Arrival arrival = new Arrival(
                arrivalRefField.getText(),
                ship.getImo(),
                arrivalDatePicker.getValue()
        );

        if (ArrivalDAO.addArrival(arrival)) {
            MessageUtil.success("تم تسجيل الوصول");
            loadArrivals();
            arrivalRefField.clear();
        } else {
            MessageUtil.error("فشل تسجيل الوصول");
        }
    }

    @FXML
    public void registerDeparture() {
        Arrival selected = arrivalTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            MessageUtil.error("اختر وصول لتسجيل المغادرة");
            return;
        }

        if (ArrivalDAO.registerDeparture(
                selected.getRef(),
                LocalDate.now()
        )) {
            MessageUtil.success("تم تسجيل المغادرة");
            loadArrivals();
        } else {
            MessageUtil.error("فشل تسجيل المغادرة");
        }
    }

    private void loadArrivals() {
        arrivalList.setAll(ArrivalDAO.getAllArrivals());
        arrivalTable.setItems(arrivalList);
    }
}
