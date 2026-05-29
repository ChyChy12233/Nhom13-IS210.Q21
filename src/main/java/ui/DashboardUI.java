package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;
public class DashboardUI {

    private BorderPane root;

    public DashboardUI(Stage stage) {

        root = new BorderPane();

        // ===== SIDEBAR =====

        VBox sidebar = new VBox(15);
        sidebar.setFillWidth(true);
        Region spacer = new Region();

VBox.setVgrow(
        spacer,
        Priority.ALWAYS
);
        // ================= USER INFO =================

VBox userBox = new VBox(8);

userBox.setPadding(
        new Insets(15)
);

userBox.setStyle("""
    -fx-border-color: rgba(255,255,255,0.1);
    -fx-border-width: 1 0 0 0;
""");

// avatar

Label avatar = new Label("NV");

avatar.setStyle("""
    -fx-background-color: #f4c542;
    -fx-text-fill: #2c1b10;
    -fx-font-size: 20px;
    -fx-font-weight: bold;
    -fx-alignment: center;
    -fx-min-width: 55px;
    -fx-min-height: 55px;
    -fx-background-radius: 50;
""");

// tên user

Label lblTen = new Label(
        "Nguyễn Văn An"
);

lblTen.setStyle("""
    -fx-text-fill: white;
    -fx-font-size: 18px;
    -fx-font-weight: bold;
""");

// role

Label lblRole = new Label(
        "Quản lý"
);

lblRole.setStyle("""
    -fx-background-color: #f4c542;
    -fx-text-fill: #2c1b10;
    -fx-padding: 5 12;
    -fx-background-radius: 20;
    -fx-font-weight: bold;
""");

VBox info = new VBox(
        5,
        lblTen,
        lblRole
);

HBox topUser = new HBox(
        12,
        avatar,
        info
);

topUser.setAlignment(
        Pos.CENTER_LEFT
);
        sidebar.setPadding(new Insets(20));

        sidebar.setPrefWidth(230);

        sidebar.getStyleClass().add("sidebar");

       Label logo = new Label("🍽  Đồng Quê");
        logo.setStyle("""
    -fx-text-fill: white;
    -fx-font-size: 30px;
    -fx-font-weight: 800;
""");
       VBox logoBox = new VBox(5, logo);

        // ===== MENU BUTTON =====

        Button btnDashboard = new Button("🏠  Dashboard");

Button btnNhanVien = new Button("👨‍🍳  Nhân viên");

Button btnMonAn = new Button("🍗  Thực đơn");

Button btnNguyenLieu = new Button("🥬  Nguyên liệu");

Button btnBanAn = new Button("🪑  Bàn ăn");

Button btnHoaDon = new Button("🧾  Hóa đơn");
Button btnLogout =
        new Button("↪ Đăng xuất");

btnLogout.setPrefWidth(230);

btnLogout.setStyle("""
    -fx-background-color: #f8f3e7;
    -fx-text-fill: #4b2e1e;
    -fx-font-size: 16px;
    -fx-font-weight: bold;
    -fx-background-radius: 12;
    -fx-padding: 12;
""");
userBox.getChildren().addAll(
        topUser,
        btnLogout
);

        Button[] buttons = {
                btnDashboard,
                btnNhanVien,
                btnMonAn,
                btnNguyenLieu,
                btnBanAn,
                btnHoaDon
        };

        for (Button btn : buttons) {

            btn.setMaxWidth(Double.MAX_VALUE);

            btn.getStyleClass().add("sidebar-button");
        }

      sidebar.getChildren().addAll(
        logoBox,
        btnDashboard,
        btnNhanVien,
        btnMonAn,
        btnNguyenLieu,
        btnBanAn,
        btnHoaDon,
         spacer,

        userBox
);
        root.setLeft(sidebar);

        // ===== CONTENT =====

        VBox content = new VBox(20);

        content.setPadding(new Insets(25));

        Label lblTitle = new Label("Dashboard");

lblTitle.setStyle("""
    -fx-font-size: 34px;
    -fx-font-weight: 800;
    -fx-text-fill: #3b2416;
""");

        // ===== CARD STATS =====

        HBox statsRow = new HBox(20);

        VBox card1 = createCard(
                "Doanh thu hôm nay",
                "340.000đ"
        );

        VBox card2 = createCard(
                "Tổng hóa đơn",
                "12"
        );

        VBox card3 = createCard(
                "Món đã bán",
                "35"
        );

        VBox card4 = createCard(
                "Nguyên liệu sắp hết",
                "2"
        );

        statsRow.getChildren().addAll(
                card1,
                card2,
                card3,
                card4
        );

        // ===== CONTENT ROW 2 =====

        HBox row2 = new HBox(20);

     VBox topMon = createBigCard(
        "🔥 Top món bán chạy",
        """
        🥇 Gà nướng
        🥈 Cơm gà
        🥉 Cháo vịt
        🍜 Miến gà
        """
);

     VBox trangThaiBan = createBigCard(
        "📍 Trạng thái bàn ăn",
        """
        🟢 Trống: 5 bàn
        🟡 Đang dùng: 3 bàn
        🔴 Đã đặt: 2 bàn
        """
);

        row2.getChildren().addAll(
                topMon,
                trangThaiBan
        );

        // ===== CONTENT ROW 3 =====

        HBox row3 = new HBox(20);

     VBox hoaDon = createBigCard(
        "🧾 Hóa đơn gần đây",
        """
        HD01 - 120.000đ
        HD02 - 350.000đ
        HD03 - 90.000đ
        """
);

        VBox nguyenLieu = createBigCard(
        "⚠ Nguyên liệu sắp hết",
        """
        🔴 Gà: còn 2kg
        🔴 Vịt: còn 1kg
        """
);

        row3.getChildren().addAll(
                hoaDon,
                nguyenLieu
        );

        content.getChildren().addAll(
                lblTitle,
                statsRow,
                row2,
                row3
        );

        root.setCenter(content);

        // ===== ACTION =====

        btnMonAn.setOnAction(e -> {

            MonAnUI monAnUI = new MonAnUI();

            root.setCenter(monAnUI.getView());
        });

        btnHoaDon.setOnAction(e -> {

            HoaDonUI hoaDonUI = new HoaDonUI();

            root.setCenter(hoaDonUI.getView());
        });

        btnBanAn.setOnAction(e -> {

            BanAnUI banAnUI = new BanAnUI();

            root.setCenter(banAnUI.getView());
        });

        btnNguyenLieu.setOnAction(e -> {

            NguyenLieuUI nguyenLieuUI = new NguyenLieuUI();

            root.setCenter(nguyenLieuUI.getView());
        });
     btnNhanVien.setOnAction(e -> {

    NhanVienUI nhanVienUI =
            new NhanVienUI();

    root.setCenter(
            nhanVienUI.getView()
    );
});
btnLogout.setOnAction(e -> {

    Alert alert = new Alert(
            Alert.AlertType.CONFIRMATION
    );

    alert.setHeaderText(null);

    alert.setContentText(
            "Bạn muốn đăng xuất?"
    );

    alert.showAndWait().ifPresent(rs -> {

        if(rs == ButtonType.OK) {

            LoginUI login =
                    new LoginUI(stage);;

            Scene scene =
                    new Scene(
                            login.getView(),
                            1400,
                            900
                    );

            scene.getStylesheets().add(
                    getClass()
                            .getResource("/css/style.css")
                            .toExternalForm()
            );

            stage.setScene(scene);
        }
    });
});
    }

    // ===== SMALL CARD =====

    private VBox createCard(
            String title,
            String value
    ) {

        Label lblTitle = new Label(title);

        lblTitle.setStyle("""
            -fx-font-size: 14px;
            -fx-text-fill: #777;
        """);

        Label lblValue = new Label(value);

        lblValue.setStyle("""
            -fx-font-size: 28px;
            -fx-font-weight: bold;
            -fx-text-fill: #f4b400;
        """);

        VBox card = new VBox(15);

        card.getChildren().addAll(
                lblTitle,
                lblValue
        );

        card.setPadding(new Insets(20));

        card.setPrefWidth(250);

        card.getStyleClass().add("dashboard-card");

        return card;
    }

    // ===== BIG CARD =====

    private VBox createBigCard(
        String title,
        String content
) {

    Label lblTitle = new Label(title);

    lblTitle.setStyle("""
        -fx-font-size: 20px;
        -fx-font-weight: 700;
        -fx-text-fill: #3b2416;
    """);

    Label lblContent = new Label(content);

    lblContent.setStyle("""
        -fx-font-size: 14px;
        -fx-text-fill: #7a6a58;
        -fx-line-spacing: 6;
    """);

    VBox card = new VBox(20);

    card.getChildren().addAll(
            lblTitle,
            lblContent
    );

    card.setPadding(new Insets(25));

    card.setPrefWidth(500);

    card.setMinHeight(180);

    card.getStyleClass().add("dashboard-card");
    if(title.contains("Top món")) {

    lblContent.setStyle("""
        -fx-font-size: 15px;
        -fx-text-fill: #e0a800;
        -fx-font-weight: 700;
        -fx-line-spacing: 8;
    """);

}
else if(title.contains("Nguyên liệu")) {

    lblContent.setStyle("""
        -fx-font-size: 15px;
        -fx-text-fill: #d9534f;
        -fx-font-weight: 700;
        -fx-line-spacing: 8;
    """);
}

    return card;
}

    public Parent getView() {

        return root;
    }
}