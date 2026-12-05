package com.example.module07.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Tab;

public class MainController {
    @FXML private Tab saleTabContainer;
    @FXML private SaleController saleTabController;

    @FXML
    public void initialize() {
        saleTabContainer.setOnSelectionChanged(event -> {
            if (saleTabContainer.isSelected()) {
                saleTabController.refreshOptions();
            }
        });
    }
}