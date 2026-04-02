package com.appas.views.panels;

import com.appas.models.User;
import com.appas.util.UIHelper;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class UploadResourcePanel extends VBox {
    public UploadResourcePanel(User user) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("Upload Resources");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Share study materials with students");
        sub.getStyleClass().add("page-sub");

        VBox formCard = UIHelper.sectionCard("Upload New Material");

        TextField titleF  = UIHelper.styledField("e.g. Chapter 6 - Collections");
        ComboBox<String> subject = UIHelper.styledCombo(
            "Java Programming", "Database Systems", "Web Frameworks", "Software Design");
        ComboBox<String> type = UIHelper.styledCombo(
            "PDF Document", "Video Link", "External Link", "MCQ Set");
        TextField fileF = UIHelper.styledField("File path or URL");

        Button upload = UIHelper.primaryBtn("Upload Resource");
        upload.setMaxWidth(220);
        upload.setOnAction(e -> {
            if (titleF.getText().trim().isEmpty() || fileF.getText().trim().isEmpty()) {
                UIHelper.errorAlert("Please fill in all fields.").showAndWait();
            } else {
                UIHelper.infoAlert("Success",
                    "Resource \"" + titleF.getText() + "\" uploaded successfully!").showAndWait();
                titleF.clear();
                fileF.clear();
            }
        });

        formCard.getChildren().addAll(
            UIHelper.fieldGroup("Resource Title", titleF),
            UIHelper.fieldGroup("Subject", subject),
            UIHelper.fieldGroup("Resource Type", type),
            UIHelper.fieldGroup("File / URL", fileF),
            upload
        );

        getChildren().addAll(new VBox(4, title, sub), formCard);
    }
}
