package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class PerformancePanel extends VBox {
    public PerformancePanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("Performance");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Subject-wise score distribution");
        sub.getStyleClass().add("page-sub");

        // Pie chart
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList(
            new PieChart.Data("Java 82%",       82),
            new PieChart.Data("Database 74%",   74),
            new PieChart.Data("Frameworks 68%", 68),
            new PieChart.Data("Design 71%",     71)
        );
        PieChart pie = new PieChart(pieData);
        pie.setTitle("Score Distribution");
        pie.setLabelsVisible(true);
        pie.setPrefHeight(300);
        pie.getStyleClass().add("app-chart");
        VBox pieCard = UIHelper.sectionCard("Score Distribution by Subject");
        pieCard.getChildren().add(pie);

        // Bar chart
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis(0, 100, 10);
        yAxis.setLabel("Score %");
        BarChart<String, Number> bar = new BarChart<>(xAxis, yAxis);
        bar.setTitle("Performance by Subject");
        bar.setPrefHeight(260);
        bar.getStyleClass().add("app-chart");
        bar.setLegendVisible(false);
        bar.setAnimated(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Score");
        series.getData().addAll(
            new XYChart.Data<>("Java",       82),
            new XYChart.Data<>("Database",   74),
            new XYChart.Data<>("Frameworks", 68),
            new XYChart.Data<>("Design",     71)
        );
        bar.getData().add(series);

        VBox barCard = UIHelper.sectionCard("Score by Subject");
        barCard.getChildren().add(bar);

        getChildren().addAll(new VBox(4, title, sub), pieCard, barCard);
    }
}
