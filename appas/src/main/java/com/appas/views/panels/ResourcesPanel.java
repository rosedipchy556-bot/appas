package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class ResourcesPanel extends VBox {
    public ResourcesPanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("Resources");
        title.getStyleClass().add("page-title");
        Label sub = new Label("All uploaded study materials");
        sub.getStyleClass().add("page-sub");

        VBox card = UIHelper.sectionCard("Available Materials");
        TableView<String[]> table = buildTable();
        card.getChildren().add(table);

        getChildren().addAll(new VBox(4, title, sub), card);
    }

    private TableView<String[]> buildTable() {
        TableView<String[]> t = new TableView<>();
        t.getStyleClass().add("app-table");
        t.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        t.getColumns().addAll(col("Title", 0), col("Type", 1), col("Subject", 2), col("Teacher", 3));
        t.getItems().addAll(
            new String[]{"OOP Concepts Ch5",     "PDF",   "Java",      "Mr. Sharma"},
            new String[]{"Spring Boot Guide",    "Video", "Framework", "Ms. Rai"},
            new String[]{"Model Questions 2024", "PDF",   "All",       "Admin"},
            new String[]{"JavaFX Basics",        "PDF",   "Java",      "Mr. Sharma"}
        );
        t.setFixedCellSize(40);
        t.setPrefHeight(210);
        return t;
    }

    @SuppressWarnings("unchecked")
    private TableColumn<String[], String> col(String name, int idx) {
        TableColumn<String[], String> c = new TableColumn<>(name);
        c.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue()[idx]));
        return c;
    }
}
