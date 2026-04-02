package com.appas.util;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class UIHelper {

    public static Label makeLabel(String text, String styleClass) {
        Label lbl = new Label(text);
        lbl.getStyleClass().add(styleClass);
        return lbl;
    }

    public static TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.getStyleClass().add("app-field");
        tf.setMaxWidth(Double.MAX_VALUE);
        return tf;
    }

    public static PasswordField styledPassword(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.getStyleClass().add("app-field");
        pf.setMaxWidth(Double.MAX_VALUE);
        return pf;
    }

    public static ComboBox<String> styledCombo(String... items) {
        ComboBox<String> cb = new ComboBox<>();
        cb.getItems().addAll(items);
        cb.getSelectionModel().selectFirst();
        cb.getStyleClass().add("app-combo");
        cb.setMaxWidth(Double.MAX_VALUE);
        return cb;
    }

    public static Button primaryBtn(String text) {
        Button b = new Button(text);
        b.getStyleClass().add("btn-primary");
        b.setMaxWidth(Double.MAX_VALUE);
        return b;
    }

    public static Button secondaryBtn(String text) {
        Button b = new Button(text);
        b.getStyleClass().add("btn-secondary");
        return b;
    }

    public static Button dangerBtn(String text) {
        Button b = new Button(text);
        b.getStyleClass().add("btn-danger");
        return b;
    }

    public static VBox fieldGroup(String labelText, Node field) {
        Label lbl = new Label(labelText.toUpperCase());
        lbl.getStyleClass().add("field-label");
        VBox box = new VBox(5, lbl, field);
        return box;
    }

    public static Label badge(String text, String color) {
        Label lbl = new Label(text);
        lbl.getStyleClass().addAll("badge", "badge-" + color);
        return lbl;
    }

    public static HBox statCard(String value, String label, String badgeText, String badgeColor) {
        Label val = new Label(value);
        val.getStyleClass().add("stat-value");
        Label lbl = new Label(label.toUpperCase());
        lbl.getStyleClass().add("stat-label");
        Label bdg = badge(badgeText, badgeColor);
        VBox card = new VBox(4, lbl, val, bdg);
        card.getStyleClass().add("stat-card");
        card.setPadding(new Insets(16));
        HBox wrap = new HBox(card);
        HBox.setHgrow(card, Priority.ALWAYS);
        return wrap;
    }

    public static VBox sectionCard(String title) {
        Label t = new Label(title);
        t.getStyleClass().add("card-title");
        VBox card = new VBox(12, t);
        card.getStyleClass().add("section-card");
        card.setPadding(new Insets(18));
        return card;
    }

    public static Alert infoAlert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        return a;
    }

    public static Alert errorAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Error");
        a.setHeaderText(null);
        a.setContentText(msg);
        return a;
    }
}
