package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AnalyticsPanel extends VBox {
    public AnalyticsPanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("Student Analytics");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Class performance overview");
        sub.getStyleClass().add("page-sub");

        HBox stats = new HBox(16,
            UIHelper.statCard("72%", "Class Average", "+4% vs last",    "green"),
            UIHelper.statCard("94%", "Top Score",     "Anita Shrestha", "blue"),
            UIHelper.statCard("4",   "Below 50%",     "Need attention", "red")
        );
        for (javafx.scene.Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);

        // Bar chart
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis(0, 100, 10);
        yAxis.setLabel("Average Score %");
        BarChart<String, Number> bar = new BarChart<>(xAxis, yAxis);
        bar.setTitle("Class Avg by Subject");
        bar.setPrefHeight(240);
        bar.getStyleClass().add("app-chart");
        bar.setLegendVisible(false);
        bar.setAnimated(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Average");
        series.getData().addAll(
            new XYChart.Data<>("Java",       78),
            new XYChart.Data<>("Database",   72),
            new XYChart.Data<>("Frameworks", 65),
            new XYChart.Data<>("Design",     70)
        );
        bar.getData().add(series);

        VBox barCard = UIHelper.sectionCard("Class Average by Subject");
        barCard.getChildren().add(bar);

        // Table
        VBox tableCard = UIHelper.sectionCard("Student Performance List");
        TableView<String[]> table = new TableView<>();
        table.getStyleClass().add("app-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
            col("Student", 0), col("ID", 1), col("Java", 2),
            col("DB", 3), col("Avg", 4), col("Status", 5)
        );
        table.getItems().addAll(
            new String[]{"Anita Shrestha", "STU-0012", "92%", "96%", "94%", "Excellent"},
            new String[]{"Ram Bahadur",    "STU-0023", "68%", "74%", "71%", "Good"},
            new String[]{"Priya Maharjan", "STU-0018", "45%", "52%", "48%", "At Risk"},
            new String[]{"Bikram Thapa",   "STU-0031", "80%", "76%", "78%", "Good"}
        );
        table.setFixedCellSize(40);
        table.setPrefHeight(220);
        tableCard.getChildren().add(table);

        getChildren().addAll(new VBox(4, title, sub), stats, barCard, tableCard);
    }

    @SuppressWarnings("unchecked")
    private TableColumn<String[], String> col(String name, int idx) {
        TableColumn<String[], String> c = new TableColumn<>(name);
        c.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue()[idx]));
        return c;
    }
}
