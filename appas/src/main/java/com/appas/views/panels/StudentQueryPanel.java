package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class StudentQueryPanel extends VBox {
    public StudentQueryPanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("My Queries");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Questions submitted to your teachers");
        sub.getStyleClass().add("page-sub");

        Button newQ = UIHelper.primaryBtn("+ Submit New Query");
        newQ.setMaxWidth(220);
        newQ.setOnAction(e -> showQueryDialog());

        VBox answeredCard = queryCard(
            "Difference between abstract class and interface?",
            "To Mr. Sharma - Java - 2 days ago",
            "I'm confused about when to use abstract class vs interface in Java.",
            "Mr. Sharma: An abstract class can have state and method implementations, " +
            "while an interface defines a contract. Use interface for multiple inheritance, " +
            "abstract class when sharing code.",
            "Answered"
        );

        VBox pendingCard = queryCard(
            "How does the Observer pattern work in Spring?",
            "To Ms. Rai - Design Patterns - 1 day ago",
            "I don't understand how we implement Observer pattern using Spring events.",
            null,
            "Pending"
        );

        getChildren().addAll(new VBox(4, title, sub), newQ, answeredCard, pendingCard);
    }

    private VBox queryCard(String qTitle, String meta, String body,
                           String response, String status) {
        Label ti = new Label(qTitle);
        ti.getStyleClass().add("query-title");
        ti.setWrapText(true);

        Label me = new Label(meta);
        me.getStyleClass().add("row-meta");

        Label bd = new Label(body);
        bd.getStyleClass().add("query-body");
        bd.setWrapText(true);

        Label statusBadge = UIHelper.badge(status, status.equals("Answered") ? "green" : "amber");
        HBox metaRow = new HBox(8, me, statusBadge);

        VBox card = new VBox(8, ti, metaRow, bd);

        if (response != null) {
            Label resp = new Label("Teacher: " + response);
            resp.getStyleClass().add("query-response");
            resp.setWrapText(true);
            card.getChildren().add(resp);
        }
        card.getStyleClass().add("query-card");
        card.setPadding(new Insets(16));
        return card;
    }

    private void showQueryDialog() {
        Dialog<Void> d = new Dialog<>();
        d.setTitle("Submit a Query");
        d.getDialogPane().getStylesheets().add(
            getClass().getResource("/styles/app.css").toExternalForm());
        d.getDialogPane().getStyleClass().add("app-dialog");
        d.getDialogPane().setPrefWidth(420);

        Label dlgTitle = new Label("Submit a Query");
        dlgTitle.getStyleClass().add("dialog-title");

        TextField qTitle = UIHelper.styledField("Short summary of your question");
        ComboBox<String> subject = UIHelper.styledCombo(
            "Java Programming", "Database Systems", "Web Frameworks", "Software Design");
        TextArea body = new TextArea();
        body.setPromptText("Explain your confusion in detail...");
        body.getStyleClass().add("app-textarea");
        body.setPrefRowCount(4);
        body.setWrapText(true);

        Button submit = UIHelper.primaryBtn("Submit Query");
        submit.setOnAction(e -> {
            if (qTitle.getText().trim().isEmpty()) {
                UIHelper.errorAlert("Please enter a query title.").showAndWait();
            } else {
                d.close();
                UIHelper.infoAlert("Query Submitted",
                    "Your query has been sent. You will be notified when the teacher responds.")
                    .showAndWait();
            }
        });

        VBox content = new VBox(14, dlgTitle,
            UIHelper.fieldGroup("Query Title", qTitle),
            UIHelper.fieldGroup("Subject", subject),
            UIHelper.fieldGroup("Your Question", body),
            submit
        );
        content.setPadding(new Insets(24));
        d.getDialogPane().setContent(content);
        d.getDialogPane().getButtonTypes().add(ButtonType.CANCEL);
        d.showAndWait();
    }
}
