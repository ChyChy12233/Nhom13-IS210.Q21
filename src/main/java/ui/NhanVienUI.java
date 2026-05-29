package ui;

import dao.NhanVienDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.NhanVien;

public class NhanVienUI {

    private VBox root;

    private TableView<NhanVien> table;

    public NhanVienUI() {

        root = new VBox(20);

        root.setPadding(new Insets(25));

        // ===== TITLE =====

        Label lblTitle = new Label(
                "Quản lý nhân viên"
        );

        lblTitle.setStyle("""
            -fx-font-size: 34px;
            -fx-font-weight: 800;
            -fx-text-fill: #3b2416;
        """);

        Label lblSub = new Label(
                "Danh sách nhân viên trong hệ thống"
        );

        lblSub.setStyle("""
            -fx-font-size: 15px;
            -fx-text-fill: #8b7355;
        """);

        VBox titleBox = new VBox(
                5,
                lblTitle,
                lblSub
        );

        // ===== STATS =====

        HBox statsRow = new HBox(20);

        VBox cardTongNV = createStatCard(
                "👥 Tổng nhân viên",
                "12"
        );

        VBox cardQuanLy = createStatCard(
                "👑 Quản lý",
                "2"
        );

        VBox cardNhanVien = createStatCard(
                "👨‍🍳 Nhân viên",
                "10"
        );

        VBox cardLuong = createStatCard(
                "💰 Lương TB",
                "8.500.000đ"
        );

        statsRow.getChildren().addAll(
                cardTongNV,
                cardQuanLy,
                cardNhanVien,
                cardLuong
        );

        // ===== SEARCH =====

        TextField txtSearch = new TextField();
        Button btnThem = new Button("➕ Thêm");
  Button btnXoa = new Button("🗑 Xóa");

Button btnRefresh = new Button("🔄 Làm mới");

btnThem.getStyleClass().add("action-button");

btnXoa.getStyleClass().add("delete-button");

btnRefresh.getStyleClass().add("refresh-button");
btnThem.setOnAction(e -> {

    Alert alert = new Alert(
            Alert.AlertType.INFORMATION
    );

    alert.setHeaderText(null);

    alert.setContentText(
            "Chưa làm form thêm 😄"
    );

    alert.showAndWait();
});
btnXoa.setOnAction(e -> {

    NhanVien nv =
            table.getSelectionModel()
                    .getSelectedItem();

    if(nv == null) {

        return;
    }

    boolean xoa =
            NhanVienDAO.deleteNhanVien(
                    nv.getMaNV()
            );

    if(xoa) {

        loadTable();
    }
});

btnRefresh.setOnAction(e -> {

    loadTable();
});

HBox actionRow = new HBox(
        15,
        btnThem,
        btnXoa,
        btnRefresh
);

        txtSearch.setPromptText(
                "Tìm kiếm nhân viên..."
        );
        txtSearch.textProperty().addListener(

        (obs, oldValue, newValue) -> {

            ObservableList<NhanVien> dsLoc =

                    FXCollections.observableArrayList();

            for(

                NhanVien nv :

                NhanVienDAO.getAllNhanVien()

            ) {

                String keyword =
                        newValue.toLowerCase();

                if(

                    nv.getMaNV()
                    .toLowerCase()
                    .contains(keyword)

                    ||

                    nv.getHoTen()
                    .toLowerCase()
                    .contains(keyword)

                    ||

                    nv.getDiaChi()
                    .toLowerCase()
                    .contains(keyword)

                    ||

                    nv.getGioiTinh()
                    .toLowerCase()
                    .contains(keyword)
                ) {

                    dsLoc.add(nv);
                }
            }

            table.setItems(dsLoc);
        }
);

        txtSearch.setPrefHeight(40);

        // ===== TABLE =====

        table = new TableView<>();
         table.setPrefHeight(500);
        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        TableColumn<NhanVien, String> colMaNV =
                new TableColumn<>("Mã NV");

        TableColumn<NhanVien, String> colHoTen =
                new TableColumn<>("Họ tên");

        TableColumn<NhanVien, String> colDiaChi =
                new TableColumn<>("Địa chỉ");

        TableColumn<NhanVien, String> colGioiTinh =
                new TableColumn<>("Giới tính");

        colMaNV.setCellValueFactory(
                new PropertyValueFactory<>("maNV")
        );

        colHoTen.setCellValueFactory(
                new PropertyValueFactory<>("hoTen")
        );

        colDiaChi.setCellValueFactory(
                new PropertyValueFactory<>("diaChi")
        );

        colGioiTinh.setCellValueFactory(
                new PropertyValueFactory<>("gioiTinh")
        );

        table.getColumns().addAll(
                colMaNV,
                colHoTen,
                colDiaChi,
                colGioiTinh
        );

        // ===== DATA =====

        ObservableList<NhanVien> dsNhanVien =
                FXCollections.observableArrayList();

        dsNhanVien.addAll(
                NhanVienDAO.getAllNhanVien()
        );

       loadTable();

        // ===== CLICK ROW =====

        table.setRowFactory(tv -> {

            TableRow<NhanVien> row =
                    new TableRow<>();

            row.setOnMouseClicked(event -> {

                if (
                        event.getClickCount() == 1
                        && !row.isEmpty()
                ) {

                    NhanVien nv =
                            row.getItem();

                    hienThiChiTietNhanVien(
                            nv
                    );
                }
            });

            return row;
        });

        // ===== CARD TABLE =====

      VBox tableCard = new VBox(
        20,
        actionRow,
        txtSearch,
        table
);
        tableCard.setPadding(
                new Insets(25)
        );

        tableCard.getStyleClass().add(
                "dashboard-card"
        );

        // ===== ROOT =====

           root.getChildren().addAll(
        titleBox,
        statsRow,
        tableCard
);
   
    }

    // ===== STAT CARD =====

    private VBox createStatCard(
            String title,
            String value
    ) {

        Label lblTitle = new Label(title);

        lblTitle.setStyle("""
            -fx-font-size: 15px;
            -fx-text-fill: #8b7355;
            -fx-font-weight: 600;
        """);

        Label lblValue = new Label(value);

        lblValue.setStyle("""
            -fx-font-size: 30px;
            -fx-font-weight: 800;
            -fx-text-fill: #3b2416;
        """);

        VBox card = new VBox(12);

        card.getChildren().addAll(
                lblTitle,
                lblValue
        );

        card.setPadding(
                new Insets(22)
        );

        card.setPrefWidth(250);

        card.getStyleClass().add(
                "dashboard-card"
        );

        return card;
    }

    // ===== POPUP DETAIL =====

    

    public Parent getView() {

        return root;
    }
    private void loadTable() {

    ObservableList<NhanVien> ds =

            FXCollections.observableArrayList(
                    NhanVienDAO.getAllNhanVien()
            );

    table.setItems(ds);
}
private void xemChiTietNhanVien(
        NhanVien nv
) {

    Stage stage = new Stage();

    GridPane grid = new GridPane();

    grid.setHgap(15);

    grid.setVgap(15);

    grid.setPadding(
            new Insets(25)
    );

    int row = 0;

    grid.add(
            new Label("Mã NV"),
            0,
            row
    );

    grid.add(
            new Label(nv.getMaNV()),
            1,
            row++
    );

    grid.add(
            new Label("Họ tên"),
            0,
            row
    );

    grid.add(
            new Label(nv.getHoTen()),
            1,
            row++
    );

    grid.add(
            new Label("SĐT"),
            0,
            row
    );

    grid.add(
            new Label(nv.getSoDT()),
            1,
            row++
    );

    grid.add(
            new Label("Địa chỉ"),
            0,
            row
    );

    grid.add(
            new Label(nv.getDiaChi()),
            1,
            row++
    );

    grid.add(
            new Label("Giới tính"),
            0,
            row
    );

    grid.add(
            new Label(nv.getGioiTinh()),
            1,
            row++
    );

    grid.add(
            new Label("Lương"),
            0,
            row
    );

    grid.add(
            new Label(
                    String.valueOf(
                            nv.getLuong()
                    )
            ),
            1,
            row++
    );

    grid.add(
            new Label("Username"),
            0,
            row
    );

    grid.add(
            new Label(
                    nv.getTenDangNhap()
            ),
            1,
            row++
    );

    grid.add(
            new Label("Vai trò"),
            0,
            row
    );

    grid.add(
            new Label(
                    nv.getVaiTro()
            ),
            1,
            row++
    );

    Scene scene =
            new Scene(grid, 700, 450);

    scene.getStylesheets().add(
            getClass()
            .getResource("/css/style.css")
            .toExternalForm()
    );

    stage.setTitle(
            "Chi tiết nhân viên"
    );

    stage.setScene(scene);

    stage.show();
}
private void hienThiChiTietNhanVien(
        NhanVien nv
) {

    Stage stage = new Stage();

    GridPane root = new GridPane();

root.setHgap(20);

root.setVgap(15);

root.setPadding(
        new Insets(25)
);

    root.setPadding(
            new Insets(20)
    );


        TextField txtMaNV =
        new TextField(
                nv.getMaNV()
        );

txtMaNV.setDisable(true);

    TextField txtHoTen =
            new TextField(
                    nv.getHoTen()
            );

    TextField txtSDT =
            new TextField(
                    nv.getSoDT()
            );

    TextField txtDiaChi =
            new TextField(
                    nv.getDiaChi()
            );

    ComboBox<String> cbGioiTinh =
            new ComboBox<>();

    cbGioiTinh.getItems().addAll(
            "Nam",
            "Nữ"
    );

    cbGioiTinh.setValue(
            nv.getGioiTinh()
    );

    TextField txtLuong =
            new TextField(
                    String.valueOf(
                            nv.getLuong()
                    )
            );

    TextField txtUsername =
            new TextField(
                    nv.getTenDangNhap()
            );

    PasswordField txtPassword =
            new PasswordField();

    txtPassword.setText(
            nv.getMatKhau()
    );

    ComboBox<String> cbVaiTro =
            new ComboBox<>();

    cbVaiTro.getItems().addAll(
            "Quản lý",
            "Nhân viên"
    );

    cbVaiTro.setValue(
            nv.getVaiTro()
    );

    Button btnUpdate =
            new Button("Lưu chỉnh sửa");
            btnUpdate.setOnAction(e -> {

    nv.setHoTen(
            txtHoTen.getText()
    );

    nv.setSoDT(
            txtSDT.getText()
    );

    nv.setDiaChi(
            txtDiaChi.getText()
    );

    nv.setGioiTinh(
            cbGioiTinh.getValue()
    );

    nv.setLuong(
            Double.parseDouble(
                    txtLuong.getText()
            )
    );

    nv.setTenDangNhap(
            txtUsername.getText()
    );

    nv.setMatKhau(
            txtPassword.getText()
    );

    nv.setVaiTro(
            cbVaiTro.getValue()
    );

    boolean sua =
            NhanVienDAO
                    .updateNhanVien(nv);

    if(sua) {

        loadTable();

        stage.close();
    }
});

    btnUpdate.getStyleClass()
            .add("action-button");
            int row = 0;

root.add(
        new Label("Mã NV"),
        0,
        row
);

root.add(
        txtMaNV,
        1,
        row++
);root.add(
        new Label("Họ tên"),
        0,
        row
);

root.add(
        txtHoTen,
        1,
        row++
);

        root.add(
        new Label("SĐT"),
        0,
        row
);

root.add(
        txtSDT,
        1,
        row++
);

root.add(
        new Label("Địa chỉ"),
        0,
        row
);

root.add(
        txtDiaChi,
        1,
        row++
);

root.add(
        new Label("Giới tính"),
        0,
        row
);

root.add(
        cbGioiTinh,
        1,
        row++
);

root.add(
        new Label("Lương"),
        0,
        row
);

root.add(
        txtLuong,
        1,
        row++
);

root.add(
        new Label("Tên đăng nhập"),
        0,
        row
);

root.add(
        txtUsername,
        1,
        row++
);

root.add(
        new Label("Mật khẩu"),
        0,
        row
);

root.add(
        txtPassword,
        1,
        row++
);

root.add(
        new Label("Vai trò"),
        0,
        row
);

root.add(
        cbVaiTro,
        1,
        row++
);

root.add(
        btnUpdate,
        1,
        row
);

Scene scene =
        new Scene(root, 400, 650);

scene.getStylesheets().add(
        getClass()
        .getResource("/css/style.css")
        .toExternalForm()
);

stage.setScene(scene);

stage.setTitle(
        "Chi tiết nhân viên"
);

stage.show();
}
}
