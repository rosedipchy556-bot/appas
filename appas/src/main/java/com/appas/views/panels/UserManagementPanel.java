package com.appas.views.panels;

import com.appas.factory.UserFactory;
import com.appas.models.User;
import com.appas.repository.UserRepository;
import com.appas.util.UIHelper;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class UserManagementPanel extends VBox {

    private final UserRepository repo = UserRepository.getInstance();
    private TableView<User> table;

    public UserManagementPanel(User admin) {
        super(20);
        setPadding(new Insets(28));
        getStyleClass().add("panel");

        Label title = new Label("User Management");
        title.getStyleClass().add("page-title");
        Label sub = new Label("Create, edit, and manage user accounts");
        sub.getStyleClass().add("page-sub");

        Button addBtn = UIHelper.primaryBtn("+ Add New User");
        addBtn.setMaxWidth(200);
        addBtn.setOnAction(e -> showAddUserDialog());

        VBox tableCard = UIHelper.sectionCard("All Users");
        table = buildTable();
        tableCard.getChildren().add(table);

        getChildren().addAll(new VBox(4, title, sub), addBtn, tableCard);
    }

    private TableView<User> buildTable() {
        TableView<User> t = new TableView<>();
        t.getStyleClass().add("app-table");
        t.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<User, String> nameCol = new TableColumn<>("Full Name");
        nameCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFullName()));

        TableColumn<User, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getUserId()));

        TableColumn<User, String> roleCol = new TableColumn<>("Role");
        roleCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRole()));

        TableColumn<User, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEmail()));

        // FIX: TableColumn<User,Void> with TableCell<User,Void> - must match generics exactly
        TableColumn<User, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(col -> new TableCell<User, Void>() {
            private final Button deact = UIHelper.dangerBtn("Deactivate");
            {
                deact.setOnAction(e -> {
                    int idx = getIndex();
                    if (idx >= 0 && idx < getTableView().getItems().size()) {
                        User u = getTableView().getItems().get(idx);
                        UIHelper.infoAlert("User Deactivated",
                            u.getFullName() + " (" + u.getUserId() + ") has been deactivated.")
                            .showAndWait();
                    }
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : deact);
            }
        });

        t.getColumns().addAll(nameCol, idCol, roleCol, emailCol, actionCol);
        t.getItems().addAll(repo.findAll());
        t.setFixedCellSize(40);
        t.setPrefHeight(260);
        return t;
    }

    private void showAddUserDialog() {
        Dialog<Void> d = new Dialog<>();
        d.setTitle("Add New User");
        d.getDialogPane().getStylesheets().add(
            getClass().getResource("/styles/app.css").toExternalForm());
        d.getDialogPane().getStyleClass().add("app-dialog");
        d.getDialogPane().setPrefWidth(400);

        Label dlgTitle = new Label("Add New User");
        dlgTitle.getStyleClass().add("dialog-title");

        TextField nameF  = UIHelper.styledField("Full name");
        TextField emailF = UIHelper.styledField("Email address");
        ComboBox<String> roleC = UIHelper.styledCombo("Student", "Teacher", "Admin");

        Label idPreview = new Label(UserFactory.generateId("Student"));
        idPreview.getStyleClass().add("id-badge-label");
        roleC.setOnAction(e -> idPreview.setText(UserFactory.generateId(roleC.getValue())));

        PasswordField passF = UIHelper.styledPassword("Temporary password");

        Button create = UIHelper.primaryBtn("Create User");
        create.setOnAction(e -> {
            if (nameF.getText().trim().isEmpty() || emailF.getText().trim().isEmpty()
                    || passF.getText().isEmpty()) {
                UIHelper.errorAlert("Please fill in all fields.").showAndWait();
                return;
            }
            if (repo.exists(emailF.getText().trim())) {
                UIHelper.errorAlert("Email already exists.").showAndWait();
                return;
            }
            User u = UserFactory.createUser(
                roleC.getValue(), nameF.getText().trim(),
                emailF.getText().trim(), passF.getText());
            repo.save(u);
            table.getItems().setAll(repo.findAll());
            d.close();
            UIHelper.infoAlert("User Created",
                "Account created!\nName: " + u.getFullName() + "\nID: " + u.getUserId())
                .showAndWait();
        });

        VBox content = new VBox(14, dlgTitle,
            UIHelper.fieldGroup("Full Name", nameF),
            UIHelper.fieldGroup("Email", emailF),
            UIHelper.fieldGroup("Role", roleC),
            UIHelper.fieldGroup("Auto ID", idPreview),
            UIHelper.fieldGroup("Password", passF),
            create
        );
        content.setPadding(new Insets(24));
        d.getDialogPane().setContent(content);
        d.getDialogPane().getButtonTypes().add(ButtonType.CANCEL);
        d.showAndWait();
    }
}
