package ui;

import dao.NguyenLieuDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.NguyenLieu;

public class NguyenLieuUI {

    private VBox root;

    private TableView<NguyenLieu> table;

    public NguyenLieuUI() {

        root = new VBox(20);

        root.setPadding(new Insets(25));

        // ===== TITLE =====

        Label lblTitle = new Label(
                "Quản lý nguyên liệu"
        );

        lblTitle.setStyle("""
            -fx-font-size: 34px;
            -fx-font-weight: 800;
            -fx-text-fill: #3b2416;
        """);

        Label lblSub = new Label(
                "Danh sách nguyên liệu trong hệ thống"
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

        VBox cardTong = createStatCard(
                "📦 Tổng nguyên liệu",
                "12"
        );

        VBox cardSapHet = createStatCard(
                "⚠ Sắp hết",
                "2"
        );

        VBox cardConNhieu = createStatCard(
                "🧅 Còn nhiều",
                "6"
        );

        VBox cardTongTon = createStatCard(
                "📊 Tổng tồn kho",
                "350kg"
        );

        statsRow.getChildren().addAll(
                cardTong,
                cardSapHet,
                cardConNhieu,
                cardTongTon
        );

        // ===== BUTTON =====

        Button btnThem = new Button("➕ Thêm");

        Button btnXoa = new Button("🗑 Xóa");

        Button btnRefresh = new Button("🔄 Làm mới");

        btnThem.getStyleClass().add(
                "action-button"
        );

        btnXoa.getStyleClass().add(
                "delete-button"
        );

        btnRefresh.getStyleClass().add(
                "refresh-button"
        );

        // ===== SEARCH =====

        TextField txtSearch = new TextField();

        txtSearch.setPromptText(
                "🔍 Tìm kiếm nguyên liệu..."
        );

        txtSearch.setPrefHeight(40);

        txtSearch.getStyleClass().add(
                "search-box"
        );

        txtSearch.textProperty().addListener(

                (obs, oldValue, newValue) -> {

                    ObservableList<NguyenLieu> dsLoc =

                            FXCollections.observableArrayList();

                    for(

                            NguyenLieu nl :

                            NguyenLieuDAO.getAllNguyenLieu()

                    ) {

                        String keyword =
                                newValue.toLowerCase();

                        if(

                                nl.getMaNL()
                                        .toLowerCase()
                                        .contains(keyword)

                                        ||

                                        nl.getTenNL()
                                                .toLowerCase()
                                                .contains(keyword)

                                        ||

                                        nl.getDonViTinh()
                                                .toLowerCase()
                                                .contains(keyword)
                        ) {

                            dsLoc.add(nl);
                        }
                    }

                    table.setItems(dsLoc);
                }
        );

        // ===== ACTION ROW =====

        HBox actionRow = new HBox(
                15,
                btnThem,
                btnXoa,
                btnRefresh
        );

        // ===== TABLE =====

        table = new TableView<>();

        table.setPrefHeight(500);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        TableColumn<NguyenLieu, String> colMaNL =
                new TableColumn<>("Mã NL");

        TableColumn<NguyenLieu, String> colTenNL =
                new TableColumn<>("Tên nguyên liệu");

        TableColumn<NguyenLieu, String> colDonVi =
                new TableColumn<>("Đơn vị tính");

        TableColumn<NguyenLieu, Double> colTon =
                new TableColumn<>("Số lượng tồn");

        colMaNL.setCellValueFactory(
                new PropertyValueFactory<>("maNL")
        );

        colTenNL.setCellValueFactory(
                new PropertyValueFactory<>("tenNL")
        );

        colDonVi.setCellValueFactory(
                new PropertyValueFactory<>("donViTinh")
        );

        colTon.setCellValueFactory(
                new PropertyValueFactory<>("soLuongTon")
        );

        table.getColumns().addAll(
                colMaNL,
                colTenNL,
                colDonVi,
                colTon
        );

        loadTable();

        // ===== CLICK ROW =====

        table.setRowFactory(tv -> {

            TableRow<NguyenLieu> row =
                    new TableRow<>();

            row.setOnMouseClicked(event -> {

                if (
                        event.getClickCount() == 1
                                && !row.isEmpty()
                ) {

                    NguyenLieu nl =
                            row.getItem();

                    hienThiChiTietNguyenLieu(
                            nl
                    );
                }
            });

            return row;
        });

        // ===== DELETE =====

        btnXoa.setOnAction(e -> {

            NguyenLieu nl =

                    table.getSelectionModel()
                            .getSelectedItem();

            if(nl == null) {

                return;
            }

            boolean xoa =

                    NguyenLieuDAO
                            .deleteNguyenLieu(
                                    nl.getMaNL()
                            );

            if(xoa) {

                loadTable();
            }
        });

        // ===== REFRESH =====

        btnRefresh.setOnAction(e -> {

            loadTable();
        });
        btnThem.setOnAction(e -> {

    Stage stage = new Stage();

    GridPane root = new GridPane();

    root.setHgap(20);

    root.setVgap(15);

    root.setPadding(
            new Insets(25)
    );

    int row = 0;

    TextField txtMa =
            new TextField(
                    taoMaNguyenLieuMoi()
            );

    txtMa.setDisable(true);

    TextField txtTen =
            new TextField();

    TextField txtDonVi =
            new TextField();

    TextField txtTon =
            new TextField();

    Button btnSave =
            new Button("Thêm nguyên liệu");

    btnSave.getStyleClass()
            .add("action-button");

    btnSave.setOnAction(ev -> {

        try {

            NguyenLieu nl =
                    new NguyenLieu(

                            txtMa.getText(),

                            txtTen.getText(),

                            txtDonVi.getText(),

                            Double.parseDouble(
                                    txtTon.getText()
                            )
                    );

            boolean them =

                    NguyenLieuDAO
                            .insertNguyenLieu(nl);

            if(them) {

                stage.close();

                Alert alert = new Alert(
                        Alert.AlertType.INFORMATION
                );

                alert.setHeaderText(null);

                alert.setContentText(
                        "Thêm nguyên liệu thành công 😄"
                );

                alert.showAndWait();
            }

        } catch(Exception ex) {

            ex.printStackTrace();
        }
    });

    root.add(
            new Label("Mã nguyên liệu"),
            0,
            row
    );

    root.add(
            txtMa,
            1,
            row++
    );

    root.add(
            new Label("Tên nguyên liệu"),
            0,
            row
    );

    root.add(
            txtTen,
            1,
            row++
    );

    root.add(
            new Label("Đơn vị tính"),
            0,
            row
    );

    root.add(
            txtDonVi,
            1,
            row++
    );

    root.add(
            new Label("Số lượng tồn"),
            0,
            row
    );

    root.add(
            txtTon,
            1,
            row++
    );

    root.add(
            btnSave,
            1,
            row
    );

    Scene scene =
            new Scene(root, 450, 350);

    scene.getStylesheets().add(
            getClass()
                    .getResource("/css/style.css")
                    .toExternalForm()
    );

    stage.setTitle(
            "Thêm nguyên liệu"
    );

    stage.setScene(scene);

    stage.show();
});
        // ===== TABLE CARD =====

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

    // ===== LOAD TABLE =====

    private void loadTable() {

        ObservableList<NguyenLieu> ds =

                FXCollections.observableArrayList(
                        NguyenLieuDAO.getAllNguyenLieu()
                );

        table.setItems(ds);
    }
private String taoMaNguyenLieuMoi() {

    int max = 0;

    for(

        NguyenLieu nl :

        NguyenLieuDAO.getAllNguyenLieu()

    ) {

        try {

            String ma = nl.getMaNL();

            int so = Integer.parseInt(
                    ma.substring(2)
            );

            if(so > max) {

                max = so;
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    return String.format(
            "NL%02d",
            max + 1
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

    // ===== DETAIL =====

    private void hienThiChiTietNguyenLieu(
            NguyenLieu nl
    ) {

        Stage stage = new Stage();

        GridPane root = new GridPane();

        root.setHgap(20);

        root.setVgap(15);

        root.setPadding(
                new Insets(25)
        );

        int row = 0;

        TextField txtMa =
                new TextField(
                        nl.getMaNL()
                );

        txtMa.setDisable(true);

        TextField txtTen =
                new TextField(
                        nl.getTenNL()
                );

        TextField txtDonVi =
                new TextField(
                        nl.getDonViTinh()
                );

        TextField txtTon =
                new TextField(
                        String.valueOf(
                                nl.getSoLuongTon()
                        )
                );

        Button btnUpdate =
                new Button("Lưu chỉnh sửa");

        btnUpdate.getStyleClass()
                .add("action-button");

        btnUpdate.setOnAction(e -> {

            nl.setTenNL(
                    txtTen.getText()
            );

            nl.setDonViTinh(
                    txtDonVi.getText()
            );

            nl.setSoLuongTon(
                    Double.parseDouble(
                            txtTon.getText()
                    )
            );

            boolean sua =

                    NguyenLieuDAO
                            .updateNguyenLieu(nl);

           if(sua) {

    stage.close();

    Alert alert = new Alert(
            Alert.AlertType.INFORMATION
    );

    alert.setHeaderText(null);

    alert.setContentText(
            "Lưu chỉnh sửa thành công 😄"
    );

    alert.showAndWait();
}
        });

        root.add(
                new Label("Mã NL"),
                0,
                row
        );

        root.add(
                txtMa,
                1,
                row++
        );

        root.add(
                new Label("Tên nguyên liệu"),
                0,
                row
        );

        root.add(
                txtTen,
                1,
                row++
        );

        root.add(
                new Label("Đơn vị tính"),
                0,
                row
        );

        root.add(
                txtDonVi,
                1,
                row++
        );

        root.add(
                new Label("Số lượng tồn"),
                0,
                row
        );

        root.add(
                txtTon,
                1,
                row++
        );

        root.add(
                btnUpdate,
                1,
                row
        );

        Scene scene =
                new Scene(root, 450, 350);

        scene.getStylesheets().add(
                getClass()
                        .getResource("/css/style.css")
                        .toExternalForm()
        );

        stage.setTitle(
                "Chi tiết nguyên liệu"
        );

        stage.setScene(scene);

        stage.show();
    }

    public Parent getView() {

        return root;
    }
}