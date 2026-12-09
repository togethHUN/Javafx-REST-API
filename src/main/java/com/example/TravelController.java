package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class TravelController {

    @FXML
    private TableColumn<?, ?> attractionCol;

    @FXML
    private TableColumn<?, ?> cityCol;

    @FXML
    private TableColumn<?, ?> countryCol;

    @FXML
    private TableColumn<?, ?> idCol;

    @FXML
    private TableView<?> travelTable;

    @FXML
    void onClickAboutButton(ActionEvent event) {

    }

    @FXML
    void onClickExitButton(ActionEvent event) {

    }

}
