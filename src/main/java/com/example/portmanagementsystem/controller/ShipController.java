package com.example.portmanagementsystem.controller;

import com.example.portmanagementsystem.dao.ShipDAO;
import com.example.portmanagementsystem.model.Ship;
import com.example.portmanagementsystem.util.MessageUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ShipController {

    @FXML private TextField imoField;
    @FXML private TextField nameField;
    @FXML private TextField companyField;

    @FXML private TableView<Ship> shipTable;
    @FXML private TableColumn<Ship, String> imoCol;
    @FXML private TableColumn<Ship, String> nameCol;
    @FXML private TableColumn<Ship, String> companyCol;

    private final ObservableList<Ship> shipList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        imoCol.setCellValueFactory(new PropertyValueFactory<>("imo"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        companyCol.setCellValueFactory(new PropertyValueFactory<>("company"));

        loadShips();
    }

    @FXML
    public void addShip() {
        Ship ship = new Ship(
                imoField.getText(),
                nameField.getText(),
                companyField.getText()
        );

        if (ShipDAO.addShip(ship)) {
            MessageUtil.success("تمت إضافة السفينة بنجاح");
            loadShips();
            clearFields();
        } else {
            MessageUtil.error("فشل إضافة السفينة");
        }
    }

    private void loadShips() {
        shipList.setAll(ShipDAO.getAllShips());
        shipTable.setItems(shipList);
    }

    private void clearFields() {
        imoField.clear();
        nameField.clear();
        companyField.clear();
    }
}
