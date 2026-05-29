package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginUI {

    private VBox root;

    public LoginUI(Stage stage) {

        // ===== Logo =====
        Label lblIcon = new Label("🍴");
        lblIcon.setStyle("""
            -fx-font-size: 40px;
            -fx-background-color: #f4c542;
            -fx-padding: 20;
            -fx-background-radius: 20;
        """);

        // ===== Tiêu đề =====
        Label lblRestaurant = new Label("Quán Ăn Đồng Quê");
        lblRestaurant.getStyleClass().add("title");

        Label lblSub = new Label("Hệ thống quản lý quán ăn");
        lblSub.getStyleClass().add("subtitle");

        VBox headerBox = new VBox(10, lblIcon, lblRestaurant, lblSub);
        headerBox.setAlignment(Pos.CENTER);

        // ===== Form đăng nhập =====
        Label lblLogin = new Label("Đăng nhập");
        lblLogin.setStyle("""
            -fx-font-size: 30px;
            -fx-font-weight: bold;
            -fx-text-fill: #3d2a1d;
        """);

        Label lblLoginSub = new Label("Nhập tài khoản để truy cập hệ thống");
        lblLoginSub.getStyleClass().add("subtitle");

        // Username
        Label lblUser = new Label("Tên đăng nhập");
        lblUser.getStyleClass().add("field-label");

        TextField txtUsername = new TextField();
        txtUsername.setPromptText("Nhập tên đăng nhập");

        // Password
        Label lblPass = new Label("Mật khẩu");
        lblPass.getStyleClass().add("field-label");

        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Nhập mật khẩu");

        // Button
        Button btnLogin = new Button("Đăng nhập");
        btnLogin.getStyleClass().add("login-button");
        btnLogin.setMaxWidth(Double.MAX_VALUE);

        btnLogin.setOnAction(e -> {

            DashboardUI dashboard = new DashboardUI(stage);

            stage.getScene().setRoot(
                dashboard.getView()
            );
        });

        // Demo account
       


        // Card
        VBox card = new VBox(
                18,
                lblLogin,
                lblLoginSub,
                lblUser,
                txtUsername,
                lblPass,
                txtPassword,
                btnLogin
        );

        card.getStyleClass().add("login-card");
        card.setMaxWidth(500);

        // Root
        root = new VBox(40, headerBox, card);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
    }

    public Parent getView() {
        return root;
    }
}