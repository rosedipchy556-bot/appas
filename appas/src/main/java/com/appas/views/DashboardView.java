package com.appas.views;

import com.appas.models.*;
import com.appas.session.SessionManager;
import com.appas.util.UIHelper;
import com.appas.views.panels.*;
import javafx.animation.FadeTransition;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

public class DashboardView {

    private final Stage stage;
    private final User user;
    private final BorderPane root = new BorderPane();
    private VBox contentArea;
    private final List<Button> navButtons = new ArrayList<>();

    public DashboardView(Stage stage, User user) {
        this.stage = stage;
        this.user = user;
        buildUI();
    }

    public BorderPane getRoot() { return root; }

    private void buildUI() {
        root.getStyleClass().add("root-pane");

        VBox sidebar = buildSidebar();
        root.setLeft(sidebar);

        contentArea = new VBox();
        contentArea.getStyleClass().add("content-area");
        ScrollPane scroll = new ScrollPane(contentArea);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.getStyleClass().add("app-scroll");
        root.setCenter(scroll);

        if (user instanceof Student) showPanel(new StudentOverviewPanel(user));
        else if (user instanceof Teacher) showPanel(new TeacherOverviewPanel(user));
        else showPanel(new AdminOverviewPanel(user));

        // Mark first nav button as active
        if (!navButtons.isEmpty()) navButtons.get(0).getStyleClass().add("nav-active");
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(0);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPrefWidth(220);

        Label logo = new Label("APPAS");
        logo.getStyleClass().add("sidebar-logo");
        Label roleLbl = new Label(user.getRole() + " Portal");
        roleLbl.getStyleClass().add("sidebar-role");
        VBox logoBox = new VBox(2, logo, roleLbl);
        logoBox.getStyleClass().add("sidebar-logo-box");
        logoBox.setPadding(new Insets(20, 16, 20, 16));

        VBox nav = new VBox(2);
        nav.setPadding(new Insets(8, 0, 8, 0));

        if (user instanceof Student) {
            nav.getChildren().addAll(
                navItem("\uD83C\uDFE0", "Overview",    () -> showPanel(new StudentOverviewPanel(user))),
                navItem("\uD83D\uDCDA", "Resources",   () -> showPanel(new ResourcesPanel(user))),
                navItem("\uD83D\uDCAC", "My Queries",  () -> showPanel(new StudentQueryPanel(user))),
                navItem("\uD83D\uDCCA", "Performance", () -> showPanel(new PerformancePanel(user)))
            );
        } else if (user instanceof Teacher) {
            nav.getChildren().addAll(
                navItem("\uD83C\uDFE0", "Overview",         () -> showPanel(new TeacherOverviewPanel(user))),
                navItem("\uD83D\uDCE4", "Upload Resources",  () -> showPanel(new UploadResourcePanel(user))),
                navItem("\uD83D\uDCAC", "Student Queries",   () -> showPanel(new TeacherQueryPanel(user))),
                navItem("\uD83D\uDCCA", "Analytics",         () -> showPanel(new AnalyticsPanel(user)))
            );
        } else {
            nav.getChildren().addAll(
                navItem("\uD83C\uDFE0", "Overview",         () -> showPanel(new AdminOverviewPanel(user))),
                navItem("\uD83D\uDC65", "User Management",  () -> showPanel(new UserManagementPanel(user))),
                navItem("\uD83D\uDCDA", "Resources",         () -> showPanel(new ResourcesPanel(user))),
                navItem("\uD83D\uDCCB", "System Reports",    () -> showPanel(new ReportsPanel(user)))
            );
        }

        VBox spacer = new VBox();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        String avatarStyle = user instanceof Student ? "av-student"
                           : user instanceof Teacher ? "av-teacher" : "av-admin";
        Label avatarLbl = new Label(user.getInitials());
        avatarLbl.getStyleClass().addAll("sidebar-avatar", avatarStyle);

        Label nameL = new Label(user.getFullName());
        nameL.getStyleClass().add("sidebar-user-name");
        Label idL = new Label(user.getUserId());
        idL.getStyleClass().add("sidebar-user-id");
        VBox userInfo = new VBox(2, nameL, idL);
        HBox userChip = new HBox(10, avatarLbl, userInfo);
        userChip.setAlignment(Pos.CENTER_LEFT);
        userChip.getStyleClass().add("user-chip");
        userChip.setPadding(new Insets(12, 16, 12, 16));

        Button logoutBtn = UIHelper.secondaryBtn("Logout");
        logoutBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setOnAction(e -> logout());
        VBox logoutBox = new VBox(8, userChip, logoutBtn);
        logoutBox.getStyleClass().add("sidebar-footer");
        logoutBox.setPadding(new Insets(12, 12, 16, 12));

        sidebar.getChildren().addAll(logoBox, nav, spacer, logoutBox);
        return sidebar;
    }

    private Button navItem(String icon, String label, Runnable action) {
        Label ic = new Label(icon);
        ic.setStyle("-fx-font-size:14px;");
        Label lbl = new Label(label);
        lbl.getStyleClass().add("nav-label");
        HBox row = new HBox(10, ic, lbl);
        row.setAlignment(Pos.CENTER_LEFT);
        Button btn = new Button();
        btn.setGraphic(row);
        btn.getStyleClass().add("nav-item");
        btn.setMaxWidth(Double.MAX_VALUE);
        navButtons.add(btn);
        btn.setOnAction(e -> {
            // FIX: use tracked list instead of parent traversal which was unreliable
            for (Button b : navButtons) b.getStyleClass().remove("nav-active");
            btn.getStyleClass().add("nav-active");
            action.run();
        });
        return btn;
    }

    private void showPanel(Node panel) {
        contentArea.getChildren().setAll(panel);
        FadeTransition ft = new FadeTransition(Duration.millis(250), panel);
        ft.setFromValue(0); ft.setToValue(1); ft.play();
    }

    private void logout() {
        SessionManager.getInstance().logout();
        LoginView lv = new LoginView(stage);
        stage.getScene().setRoot(lv.getRoot());
        FadeTransition ft = new FadeTransition(Duration.millis(300), lv.getRoot());
        ft.setFromValue(0); ft.setToValue(1); ft.play();
    }
}
