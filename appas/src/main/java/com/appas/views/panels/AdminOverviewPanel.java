package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class AdminOverviewPanel extends VBox {
    public AdminOverviewPanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("System Overview");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Platform-wide metrics at a glance");
        sub.getStyleClass().add("page-sub");

        HBox stats = new HBox(16,
            UIHelper.statCard("147", "Total Users", "Active",   "blue"),
            UIHelper.statCard("118", "Students",    "Enrolled", "green"),
            UIHelper.statCard("24",  "Teachers",    "Faculty",  "amber")
        );
        for (javafx.scene.Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);

        VBox logCard = UIHelper.sectionCard("Recent System Logs");
        logCard.getChildren().addAll(
            logRow("\u2705", "New student registered: Sita KC",  "Auto-ID: STU-0119 - 12 min ago"),
            logRow("\uD83D\uDCCA", "System report generated: PDF","By Admin - Monthly performance - 1 hr ago"),
            logRow("\uD83D\uDD12", "User deactivated: old_user_89","By Admin - Policy violation - 2 hrs ago")
        );

        getChildren().addAll(new VBox(4, title, sub), stats, logCard);
    }

    private HBox logRow(String icon, String t, String m) {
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
