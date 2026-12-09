/*
* File: TravelController.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft II/N
* Date: 2026-12-09
* Github: https://github.com/togethHUN/
* Licenc: MIT
*/


package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

public class TravelController {

    @FXML
    private TableColumn<Travel, String> attractionCol;

    @FXML
    private TableColumn<Travel, String> cityCol;

    @FXML
    private TableColumn<Travel, String> countryCol;

    @FXML
    private TableColumn<Travel, Integer> idCol;

    @FXML
    private TableView<Travel> travelTable;

    List<Travel> travelList;

    @FXML
    void initialize() {
        System.out.println("Init...");
        initCols();
        startLoad();
        
    }

    void initCols() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        countryCol.setCellValueFactory(new PropertyValueFactory<>("country"));
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        attractionCol.setCellValueFactory(new PropertyValueFactory<>("attraction"));
    }

    void startLoad() {
        TravelRepository repo = new TravelRepository();
        travelList = repo.findAll();
        travelTable.getItems().addAll(travelList);
    }


    @FXML
    void onClickAboutButton(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Travel");
        alert.setContentText("Travel\nVerzió: 1.0\nJavaFX\nSzerző: Tóth Gergely\nLicenc: MIT\nCsoport: Szoft II/N\n2026-12-09");
        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }



}
