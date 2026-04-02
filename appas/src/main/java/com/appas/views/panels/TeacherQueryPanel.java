package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class TeacherQueryPanel extends VBox {
    public TeacherQueryPanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("Student Queries");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Respond to questions from your students");
        sub.getStyleClass().add("page-sub");

        VBox pending  = buildPendingQuery(
            "How does Observer pattern work in Spring?",
            "Ram Bahadur (STU-0023) - Java - 1 hour ago",
            "Can you show a code example of Observer pattern using Spring events?"
        );
        VBox answered = buildAnsweredQuery(
            "Difference between JPA and JDBC?",
            "Priya Maharjan (STU-0018) - Database - 3 hours ago",
            "When do I use raw JDBC vs Spring Data JPA?",
            "JPA abstracts CRUD operations via ORM. Use JDBC for complex queries, " +
            "JPA for standard CRUD and entity relationships."
        );

        getChildren().addAll(new VBox(4, title, sub), pending, answered);
    }

    private VBox buildPendingQuery(String qTitle, String meta, String body) {
        Label ti = new Label(qTitle);
        ti.getStyleClass().add("query-title");
        ti.setWrapText(true);

        Label me = new Label(meta);
        me.getStyleClass().add("row-meta");

        Label bd = new Label(body);
        bd.getStyleClass().add("query-body");
        bd.setWrapText(true);

        Label st = UIHelper.badge("Pending", "amber");
        HBox metaRow = new HBox(8, me, st);

        TextArea reply = new TextArea();
        reply.setPromptText("Type your response...");
        reply.getStyleClass().add("app-textarea");
        reply.setPrefRowCount(3);
        reply.setWrapText(true);

        Button send = UIHelper.primaryBtn("Send Response");
        send.setMaxWidth(180);
        send.setOnAction(e -> {
            if (reply.getText().trim().isEmpty()) {
                UIHelper.errorAlert("Please type a response.").showAndWait();
            } else {
                UIHelper.infoAlert("Response Sent",
                    "Your response has been sent. The student has been notified.").showAndWait();
                reply.clear();
            }
        });

        VBox card = new VBox(10, ti, metaRow, bd,
            UIHelper.fieldGroup("Your Response", reply), send);
        card.getStyleClass().add("query-card");
        card.setPadding(new Insets(16));
        return card;
    }

    private VBox buildAnsweredQuery(String qTitle, String meta, String body, String response) {
        Label ti = new Label(qTitle);
        ti.getStyleClass().add("query-title");
        ti.setWrapText(true);

        Label me = new Label(meta);
        me.getStyleClass().add("row-meta");

        Label bd = new Label(body);
        bd.getStyleClass().add("query-body");
        bd.setWrapText(true);

        Label st = UIHelper.badge("Answered", "green");
        HBox metaRow = new HBox(8, me, st);

        Label re = new Label("Your reply: " + response);
        re.getStyleClass().add("query-response");
        re.setWrapText(true);

        VBox card = new VBox(10, ti, metaRow, bd, re);
        card.getStyleClass().add("query-card");
        card.setPadding(new Insets(16));
        return card;
    }
}
