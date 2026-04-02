package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class TeacherOverviewPanel extends VBox {
    public TeacherOverviewPanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("Teacher Dashboard");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Manage your class efficiently");
        sub.getStyleClass().add("page-sub");

        HBox stats = new HBox(16,
            UIHelper.statCard("12", "Resources", "Uploaded",  "blue"),
            UIHelper.statCard("8",  "Queries",   "3 pending", "amber"),
            UIHelper.statCard("34", "Students",  "Active",    "green")
        );
        for (javafx.scene.Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);

        VBox actCard = UIHelper.sectionCard("Recent Activity");
        actCard.getChildren().addAll(
            actRow("\u2705", "Answered query from Sita Thapa", "Observer Pattern - 2 hrs ago"),
            actRow("\uD83D\uDCE4", "Uploaded OOP Notes Ch6",   "PDF - 3.1 MB - Java subject"),
            actRow("?",           "New query: Observer help",  "From Ram Bahadur - 1 hr ago")
        );

        getChildren().addAll(new VBox(4, title, sub), stats, actCard);
    }

    private HBox actRow(String icon, String t, String m) {
        Label ic = new Label(icon);
        ic.setStyle("-fx-font-size:16px;");
        Label ti = new Label(t);
        ti.getStyleClass().add("row-title");
        Label me = new Label(m);
        me.getStyleClass().add("row-meta");
        VBox txt = new VBox(2, ti, me);
        HBox row = new HBox(14, ic, txt);
        row.getStyleClass().add("list-row");
        row.setPadding(new Insets(8, 0, 8, 0));
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }
}
