package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class StudentOverviewPanel extends VBox {

    public StudentOverviewPanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("Welcome back, " + user.getFullName().split(" ")[0] + " \uD83D\uDC4B");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Here's your academic snapshot for today");
        sub.getStyleClass().add("page-sub");

        HBox stats = new HBox(16,
            UIHelper.statCard("18", "Resources", "+3 new",    "blue"),
            UIHelper.statCard("5",  "Queries",   "3 answered","green"),
            UIHelper.statCard("74%","Avg Score",  "Improving", "amber")
        );
        for (javafx.scene.Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);

        VBox resCard = UIHelper.sectionCard("Recent Resources");
        resCard.getChildren().addAll(
            resourceRow("\uD83D\uDCC4", "Chapter 5 - OOP Concepts",     "Mr. Sharma - PDF - 2.3 MB"),
            resourceRow("\uD83C\uDFAC", "Spring Boot Tutorial",          "Ms. Rai - Video - 45 min"),
            resourceRow("\uD83D\uDCDD", "MCQ Practice Set - Java",       "Mr. Sharma - Quiz - 50 Qs")
        );

        VBox actCard = UIHelper.sectionCard("Quick Actions");
        Button qBtn = UIHelper.primaryBtn("Submit a Query");
        qBtn.setMaxWidth(240);
        actCard.getChildren().add(qBtn);

        getChildren().addAll(new VBox(4, title, sub), stats, resCard, actCard);
    }

    private HBox resourceRow(String icon, String title, String meta) {
        Label ic = new Label(icon);
        ic.setStyle("-fx-font-size:18px;");
        Label ti = new Label(title);
        ti.getStyleClass().add("row-title");
        Label me = new Label(meta);
        me.getStyleClass().add("row-meta");
        VBox text = new VBox(2, ti, me);
        HBox row = new HBox(14, ic, text);
        row.getStyleClass().add("list-row");
        row.setPadding(new Insets(8, 0, 8, 0));
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }
}
