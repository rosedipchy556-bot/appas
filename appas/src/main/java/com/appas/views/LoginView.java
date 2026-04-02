package com.appas.views;

import com.appas.factory.UserFactory;
import com.appas.models.User;
import com.appas.repository.UserRepository;
import com.appas.session.SessionManager;
import com.appas.util.UIHelper;
import javafx.animation.FadeTransition;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Optional;

public class LoginView {

    private final Stage stage;
    private final StackPane root = new StackPane();
    private final UserRepository repo = UserRepository.getInstance();

    private TextField loginEmailField;
    private PasswordField loginPassField;
    private TextField loginPassVisible;
    private boolean loginPassShown = false;
    private ComboBox<String> loginRoleCombo;

    private TextField regNameField;
    private ComboBox<String> regRoleCombo;
    private Label regIdLabel;
    private TextField regEmailField;
    private PasswordField regPassField;
    private TextField regPassVisible;
    private PasswordField regPass2Field;
    private TextField regPass2Visible;
    private boolean regPassShown = false;
    private boolean regPass2Shown = false;

    public LoginView(Stage stage) {
        this.stage = stage;
        buildUI();
    }

    public StackPane getRoot() { return root; }

    private void buildUI() {
        VBox leftPanel = buildLeftPanel();
        VBox rightPanel = buildLoginForm();
        HBox mainLayout = new HBox(leftPanel, rightPanel);
        HBox.setHgrow(leftPanel, Priority.NEVER);
        HBox.setHgrow(rightPanel, Priority.ALWAYS);
        mainLayout.setMinHeight(660);
        root.getChildren().add(mainLayout);
        root.getStyleClass().add("root-pane");
        FadeTransition ft = new FadeTransition(Duration.millis(500), root);
        ft.setFromValue(0); ft.setToValue(1); ft.play();
    }

    private VBox buildLeftPanel() {
        VBox panel = new VBox(20);
        panel.setPrefWidth(340);
        panel.getStyleClass().add("left-panel");
        panel.setPadding(new Insets(50, 40, 50, 40));
        panel.setAlignment(Pos.TOP_LEFT);

        Label logo = new Label("APPAS");
        logo.getStyleClass().add("logo-text");
        Label sub = new Label("Academic Progress &\nPerformance Analysis System");
        sub.getStyleClass().add("logo-sub");
        sub.setWrapText(true);

        VBox spacer = new VBox();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        VBox[] features = {
            featureItem("\uD83D\uDCDA", "Resources", "Study materials & model questions"),
            featureItem("\uD83D\uDCAC", "Q&A System", "Teacher-student query platform"),
            featureItem("\uD83D\uDCCA", "Analytics", "Visual performance tracking"),
            featureItem("\uD83D\uDD10", "Role Access", "Secure role-based dashboards")
        };

        Label demoHint = new Label("Demo Accounts:");
        demoHint.getStyleClass().add("demo-hint-title");
        Label demoInfo = new Label(
            "student@appas.edu / password\n" +
            "teacher@appas.edu / password\n" +
            "admin@appas.edu   / password"
        );
        demoInfo.getStyleClass().add("demo-hint");
        demoInfo.setWrapText(true);

        panel.getChildren().addAll(logo, sub, spacer);
        for (VBox f : features) panel.getChildren().add(f);
        panel.getChildren().add(new VBox(5, demoHint, demoInfo));
        return panel;
    }

    private VBox featureItem(String icon, String title, String desc) {
        Label ic = new Label(icon);
        ic.setStyle("-fx-font-size:20px;");
        Label ti = new Label(title);
        ti.getStyleClass().add("feat-title");
        Label de = new Label(desc);
        de.getStyleClass().add("feat-desc");
        VBox text = new VBox(2, ti, de);
        HBox row = new HBox(12, ic, text);
        row.setAlignment(Pos.CENTER_LEFT);
        VBox wrap = new VBox(row);
        wrap.getStyleClass().add("feat-item");
        wrap.setPadding(new Insets(10, 14, 10, 14));
        return wrap;
    }

    private VBox buildLoginForm() {
        VBox form = new VBox(0);
        form.getStyleClass().add("right-panel");
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(60, 60, 60, 60));

        Label title = new Label("Welcome Back");
        title.getStyleClass().add("form-title");
        Label subtitle = new Label("Sign in to your account");
        subtitle.getStyleClass().add("form-subtitle");

        loginEmailField = UIHelper.styledField("e.g. student@appas.edu");
        VBox emailGroup = UIHelper.fieldGroup("Email Address", loginEmailField);

        loginPassField = UIHelper.styledPassword("Enter your password");
        loginPassVisible = UIHelper.styledField("Enter your password");
        loginPassVisible.setVisible(false);
        loginPassVisible.setManaged(false);
        Button eyeBtn = eyeButton();
        eyeBtn.setOnAction(e -> {
            loginPassShown = !loginPassShown;
            togglePasswordVisibility(loginPassField, loginPassVisible, eyeBtn, loginPassShown);
        });
        StackPane passStack = new StackPane(loginPassField, loginPassVisible, rightAligned(eyeBtn));
        VBox passGroup = UIHelper.fieldGroup("Password", passStack);

        loginRoleCombo = UIHelper.styledCombo("Student", "Teacher", "Admin");
        VBox roleGroup = UIHelper.fieldGroup("Login As", loginRoleCombo);

        Button loginBtn = UIHelper.primaryBtn("Sign In");
        loginBtn.setOnAction(e -> handleLogin());

        Separator sep = new Separator();
        sep.getStyleClass().add("form-sep");

        Label noAcc = new Label("Don't have an account?");
        noAcc.getStyleClass().add("switch-label");
        Hyperlink regLink = new Hyperlink("Register here");
        regLink.getStyleClass().add("hyper-link");
        regLink.setOnAction(e -> showRegisterDialog());
        HBox switchRow = new HBox(6, noAcc, regLink);
        switchRow.setAlignment(Pos.CENTER);

        VBox formBox = new VBox(16,
            title, subtitle,
            emailGroup, passGroup, roleGroup,
            loginBtn, sep, switchRow
        );
        formBox.setAlignment(Pos.CENTER_LEFT);
        formBox.setMaxWidth(380);

        form.getChildren().add(formBox);
        return form;
    }

    // FIX: removed 'return' inside lambda - not allowed in void lambda context
    private void handleLogin() {
        String email = loginEmailField.getText().trim();
        String pass = loginPassShown ? loginPassVisible.getText() : loginPassField.getText();
        String role = loginRoleCombo.getValue();

        if (email.isEmpty() || pass.isEmpty()) {
            showError("Please fill in all fields."); return;
        }
        if (!repo.exists(email)) {
            showError("No account found with that email."); return;
        }
        if (!repo.authenticate(email, pass)) {
            showError("Incorrect password. Please try again."); return;
        }

        Optional<User> userOpt = repo.findByEmail(email);
        if (userOpt.isEmpty()) {
            showError("User not found."); return;
        }
        User user = userOpt.get();
        if (!user.getRole().equalsIgnoreCase(role)) {
            showError("Role mismatch. This account is registered as: " + user.getRole()); return;
        }
        SessionManager.getInstance().setCurrentUser(user);
        openDashboard(user);
    }

    private void openDashboard(User user) {
        DashboardView dash = new DashboardView(stage, user);
        stage.getScene().setRoot(dash.getRoot());
        FadeTransition ft = new FadeTransition(Duration.millis(400), dash.getRoot());
        ft.setFromValue(0); ft.setToValue(1); ft.play();
    }

    private void showRegisterDialog() {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Create Account");
        dialog.getDialogPane().getStylesheets().add(
            getClass().getResource("/styles/app.css").toExternalForm());
        dialog.getDialogPane().getStyleClass().add("app-dialog");
        dialog.getDialogPane().setPrefWidth(440);

        Label title = new Label("Create Account");
        title.getStyleClass().add("dialog-title");
        Label sub = new Label("Your academic ID is auto-generated");
        sub.getStyleClass().add("dialog-sub");

        regNameField = UIHelper.styledField("Your full name");
        regRoleCombo = UIHelper.styledCombo("Student", "Teacher", "Admin");
        regIdLabel = new Label(UserFactory.generateId("Student"));
        regIdLabel.getStyleClass().add("id-badge-label");

        regRoleCombo.setOnAction(e ->
            regIdLabel.setText(UserFactory.generateId(regRoleCombo.getValue())));

        regEmailField = UIHelper.styledField("you@university.edu");

        regPassField = UIHelper.styledPassword("Create a strong password");
        regPassVisible = UIHelper.styledField("Create a strong password");
        regPassVisible.setVisible(false);
        regPassVisible.setManaged(false);
        Button eye1 = eyeButton();
        eye1.setOnAction(e -> {
            regPassShown = !regPassShown;
            togglePasswordVisibility(regPassField, regPassVisible, eye1, regPassShown);
        });
        StackPane passWrap1 = new StackPane(regPassField, regPassVisible, rightAligned(eye1));

        regPass2Field = UIHelper.styledPassword("Repeat your password");
        regPass2Visible = UIHelper.styledField("Repeat your password");
        regPass2Visible.setVisible(false);
        regPass2Visible.setManaged(false);
        Button eye2 = eyeButton();
        eye2.setOnAction(e -> {
            regPass2Shown = !regPass2Shown;
            togglePasswordVisibility(regPass2Field, regPass2Visible, eye2, regPass2Shown);
        });
        StackPane passWrap2 = new StackPane(regPass2Field, regPass2Visible, rightAligned(eye2));

        // FIX: replaced anonymous initializer double-brace ({{...}}) with explicit code
        TextField idDisplayField = UIHelper.styledField("Auto-generated");
        idDisplayField.setEditable(false);
        idDisplayField.setOpacity(0.6);
        idDisplayField.setMaxWidth(Double.MAX_VALUE);
        HBox idRow = new HBox(10, idDisplayField, regIdLabel);
        HBox.setHgrow(idDisplayField, Priority.ALWAYS);
        idRow.setAlignment(Pos.CENTER_LEFT);

        Button createBtn = UIHelper.primaryBtn("Create Account");
        createBtn.setOnAction(e -> {
            if (handleRegister()) dialog.close();
        });

        VBox content = new VBox(14,
            title, sub,
            UIHelper.fieldGroup("Full Name", regNameField),
            UIHelper.fieldGroup("Role", regRoleCombo),
            UIHelper.fieldGroup("Auto-Generated ID", idRow),
            UIHelper.fieldGroup("Email Address", regEmailField),
            UIHelper.fieldGroup("Password", passWrap1),
            UIHelper.fieldGroup("Confirm Password", passWrap2),
            createBtn
        );
        content.setPadding(new Insets(24));

        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CANCEL);
        dialog.showAndWait();
    }

    private boolean handleRegister() {
        String name  = regNameField.getText().trim();
        String role  = regRoleCombo.getValue();
        String email = regEmailField.getText().trim();
        String pass  = regPassShown  ? regPassVisible.getText()  : regPassField.getText();
        String pass2 = regPass2Shown ? regPass2Visible.getText() : regPass2Field.getText();

        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || pass2.isEmpty()) {
            showError("Please fill in all fields."); return false;
        }
        if (!pass.equals(pass2)) {
            showError("Passwords do not match."); return false;
        }
        if (repo.exists(email)) {
            showError("An account with this email already exists."); return false;
        }

        User user = UserFactory.createUser(role, name, email, pass);
        repo.save(user);
        UIHelper.infoAlert("Account Created",
            "Welcome, " + name + "!\nYour ID: " + user.getUserId() +
            "\nYou can now sign in with your email and password.").showAndWait();
        loginEmailField.setText(email);
        return true;
    }

    private Button eyeButton() {
        Button b = new Button("\uD83D\uDC41");
        b.getStyleClass().add("eye-btn");
        return b;
    }

    private StackPane rightAligned(Node node) {
        StackPane sp = new StackPane(node);
        StackPane.setAlignment(node, Pos.CENTER_RIGHT);
        sp.setPickOnBounds(false);
        sp.setPadding(new Insets(0, 8, 0, 0));
        return sp;
    }

    private void togglePasswordVisibility(PasswordField pf, TextField tf, Button btn, boolean show) {
        if (show) {
            tf.setText(pf.getText());
            pf.setVisible(false); pf.setManaged(false);
            tf.setVisible(true);  tf.setManaged(true);
            btn.setText("\uD83D\uDE48");
        } else {
            pf.setText(tf.getText());
            tf.setVisible(false); tf.setManaged(false);
            pf.setVisible(true);  pf.setManaged(true);
            btn.setText("\uD83D\uDC41");
        }
    }

    private void showError(String msg) {
        UIHelper.errorAlert(msg).showAndWait();
    }
}
