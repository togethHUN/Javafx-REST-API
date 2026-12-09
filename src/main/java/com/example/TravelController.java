package com.example;

import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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

    }

    @FXML
    void onClickExitButton(ActionEvent event) {

    }



}
