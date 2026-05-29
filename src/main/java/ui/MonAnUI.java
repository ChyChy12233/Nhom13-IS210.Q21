package ui;

import dao.LoaiMonDAO;
import dao.MonAnDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.LoaiMon;
import model.MonAn;

import java.io.File;
import java.util.ArrayList;

public class MonAnUI {

    private VBox root;

    private TilePane grid;

    private TextField txtSearch;

    private ComboBox<String> cboLocLoai;

    public MonAnUI() {

        root = new VBox(25);

        root.setPadding(
                new Insets(25)
        );

        // ================= TITLE =================

        Label lblTitle = new Label(
                "Quản lý thực đơn"
        );

        lblTitle.setStyle("""
            -fx-font-size: 34px;
            -fx-font-weight: bold;
            -fx-text-fill: #4b2e1e;
        """);

        Label lblSub = new Label(
                "Quản lý món ăn trong hệ thống"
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

        // ================= STATS =================

        HBox statsRow = new HBox(20);

        VBox cardTongMon = taoTheThongKe(
                "🍽 Tổng món",
                "12"
        );

        VBox cardConBan = taoTheThongKe(
                "🔥 Còn bán",
                "9"
        );

        VBox cardHet = taoTheThongKe(
                "⚠ Hết món",
                "3"
        );

        VBox cardLoai = taoTheThongKe(
                "📂 Loại món",
                "4"
        );

        statsRow.getChildren().addAll(
                cardTongMon,
                cardConBan,
                cardHet,
                cardLoai
        );

        // ================= SEARCH =================

        txtSearch = new TextField();

        txtSearch.setPromptText(
                "🔍 Tìm món ăn..."
        );

        txtSearch.setPrefWidth(300);

        cboLocLoai = new ComboBox<>();

        cboLocLoai.getItems().add(
                "Tất cả"
        );

        for(
                LoaiMon lm :
                LoaiMonDAO.getAllLoaiMon()
        ) {

            cboLocLoai.getItems().add(
                    lm.getTenLoai()
            );
        }

        cboLocLoai.setValue(
                "Tất cả"
        );

        Button btnThem = new Button(
                "➕ Thêm món ăn"
        );

        btnThem.getStyleClass()
                .add("action-button");
        HBox actionRow = new HBox(
                15,
                txtSearch,
                cboLocLoai,
                btnThem
        );

        actionRow.setAlignment(
                Pos.CENTER_LEFT
        );

        // ================= GRID =================

        grid = new TilePane();

        grid.setHgap(20);

        grid.setVgap(20);

        grid.setPrefColumns(4);

        ScrollPane scroll = new ScrollPane(grid);

        scroll.setFitToWidth(true);

        VBox.setVgrow(
                scroll,
                Priority.ALWAYS
        );

        // ================= ROOT =================

        root.getChildren().addAll(
                titleBox,
                statsRow,
                actionRow,
                scroll
        );

        // ================= LOAD =================

        loadCard();

        // ================= SEARCH =================

        txtSearch.textProperty().addListener(
                (obs, oldV, newV) -> {

                    loadCard();
                }
        );

        // ================= FILTER =================

        cboLocLoai.setOnAction(e -> {

            loadCard();
        });

        // ================= ADD =================

        btnThem.setOnAction(e -> {

            hienThiFormThem();
        });
    }

    // ====================================================

    private void loadCard() {

        grid.getChildren().clear();

        ArrayList<MonAn> list =
                MonAnDAO.getAllMonAn();

        String keyword =
                txtSearch.getText()
                        .toLowerCase();

        String loai =
                cboLocLoai.getValue();

        for(MonAn ma : list) {

            boolean matchSearch =

                    ma.getTenMon()
                            .toLowerCase()
                            .contains(keyword);

            boolean matchLoai =

                    loai.equals("Tất cả")

                    ||

                    ma.getTenLoai()
                            .equals(loai);

            if(
                    matchSearch
                    &&
                    matchLoai
            ) {

                VBox card =
                        taoCardMonAn(ma);

                grid.getChildren().add(card);
            }
        }
    }

    // ====================================================

    private VBox taoCardMonAn(
            MonAn ma
    ) {

        VBox card = new VBox(12);

        card.setPrefWidth(240);

        card.setPadding(
                new Insets(15)
        );

        card.getStyleClass()
                .add("dashboard-card");

        // ================= IMAGE =================

        ImageView img =
                new ImageView();

        try {

            Image image =
                    new Image(
                            "file:" +
                            ma.getHinhAnh()
                    );

            img.setImage(image);

        } catch(Exception e) {

            e.printStackTrace();
        }

        img.setFitWidth(210);

        img.setFitHeight(150);

        img.setPreserveRatio(false);

        // ================= NAME =================

        Label lblTen = new Label(
                ma.getTenMon()
        );

        lblTen.setStyle("""
            -fx-font-size: 18px;
            -fx-font-weight: bold;
            -fx-text-fill: #4b2e1e;
        """);

        // ================= CATEGORY =================

        Label lblLoai = new Label(
                ma.getTenLoai()
        );

        lblLoai.setStyle("""
            -fx-background-color: #f4c542;
            -fx-padding: 5 10;
            -fx-background-radius: 10;
            -fx-text-fill: #4b2e1e;
            -fx-font-weight: bold;
        """);

        // ================= PRICE =================

        Label lblGia = new Label(

                String.format(
                        "%,.0f VNĐ",
                        ma.getDonGia()
                )
        );

        lblGia.setStyle("""
            -fx-font-size: 17px;
            -fx-font-weight: bold;
            -fx-text-fill: #e67e22;
        """);

        // ================= DESCRIPTION =================

        Label lblMoTa = new Label(
                ma.getMoTa()
        );

        lblMoTa.setWrapText(true);

        // ================= STATUS =================

        Label lblTrangThai =
                new Label(
                        ma.getTrangThai()
                );

        if(
                ma.getTrangThai()
                        .equals("Còn bán")
        ) {

            lblTrangThai.setStyle("""
                -fx-background-color: #d4edda;
                -fx-text-fill: #155724;
                -fx-padding: 5 10;
                -fx-background-radius: 10;
            """);

        } else {

            lblTrangThai.setStyle("""
                -fx-background-color: #f8d7da;
                -fx-text-fill: #721c24;
                -fx-padding: 5 10;
                -fx-background-radius: 10;
            """);
        }

        // ================= BUTTON =================

        Button btnSua =
                new Button("✏ Sửa");

        Button btnXoa =
                new Button("🗑 Xóa");

        btnSua.getStyleClass()
                .add("action-button");

        btnXoa.getStyleClass()
                .add("delete-button");

        HBox action = new HBox(
                10,
                btnSua,
                btnXoa
        );

        // ================= DELETE =================

        btnXoa.setOnAction(e -> {

            boolean xoa =

                    MonAnDAO.deleteMonAn(
                            ma.getMaMon()
                    );

            if(xoa) {

                loadCard();
            }
        });
       btnSua.setOnAction(e -> {

    hienThiFormSua(ma);
}); 

        // ================= CARD =================

        card.getChildren().addAll(
                img,
                lblTen,
                lblLoai,
                lblGia,
                lblMoTa,
                lblTrangThai,
                action
        );

        return card;
    }

    // ====================================================

    private void hienThiFormThem() {

    String maMoi =
            MonAnDAO.taoMaMonMoi();

    Stage stage = new Stage();

    VBox root = new VBox(25);

    root.setPadding(
            new Insets(25)
    );

    root.setStyle("""
        -fx-background-color: #fdf6e3;
    """);

    // ================= FIELD =================

    TextField txtMa =
            new TextField(maMoi);

    txtMa.setDisable(true);

    TextField txtTen =
            new TextField();

    TextField txtGia =
            new TextField();

    TextField txtDonVi =
            new TextField();

    TextArea txtMoTa =
            new TextArea();

    txtMoTa.setPrefRowCount(5);

    ComboBox<LoaiMon> cboLoai =
            new ComboBox<>();

    cboLoai.getItems().addAll(
            LoaiMonDAO.getAllLoaiMon()
    );

    ComboBox<String> cboTrangThai =
            new ComboBox<>();

    cboTrangThai.getItems().addAll(
            "Còn bán",
            "Hết"
    );

    cboTrangThai.setValue(
            "Còn bán"
    );

    // ================= IMAGE =================

    ImageView preview =
            new ImageView();

    preview.setFitWidth(250);

    preview.setFitHeight(180);

    preview.setPreserveRatio(false);

    Button btnUpload =
            new Button("📷 Chọn ảnh");

    final String[] path = {""};

    btnUpload.setOnAction(e -> {

        FileChooser chooser =
                new FileChooser();

        File file =
                chooser.showOpenDialog(stage);

        if(file != null) {

            path[0] =
                    file.getAbsolutePath();

            Image image =
                    new Image(
                            file.toURI()
                                    .toString()
                    );

            preview.setImage(image);
        }
    });

    // ================= BUTTON =================

    Button btnSave =
            new Button("➕ Thêm món ăn");

    btnSave.getStyleClass()
            .add("action-button");

    btnSave.setOnAction(e -> {

        try {

            MonAn ma =
                    new MonAn(

                            txtMa.getText(),

                            txtTen.getText(),

                            cboLoai.getValue()
                                    .getMaLoai(),

                            cboLoai.getValue()
                                    .getTenLoai(),

                            Double.parseDouble(
                                    txtGia.getText()
                            ),

                            txtDonVi.getText(),

                            cboTrangThai.getValue(),

                            path[0],

                            txtMoTa.getText()
                    );

            boolean them =
                    MonAnDAO.insertMonAn(ma);

            if(them) {

                loadCard();

                stage.close();
            }

        } catch(Exception ex) {

            ex.printStackTrace();
        }
    });

    // ================= STYLE SIZE =================

    txtMa.setMaxWidth(Double.MAX_VALUE);

    txtTen.setMaxWidth(Double.MAX_VALUE);

    txtGia.setMaxWidth(Double.MAX_VALUE);

    txtDonVi.setMaxWidth(Double.MAX_VALUE);

    cboLoai.setMaxWidth(Double.MAX_VALUE);

    cboTrangThai.setMaxWidth(Double.MAX_VALUE);

    txtMoTa.setMaxWidth(Double.MAX_VALUE);

    // ================= LEFT =================

    VBox leftBox = new VBox(
            15,

            new Label("Mã món"),
            txtMa,

            new Label("Tên món"),
            txtTen,

            new Label("Loại món"),
            cboLoai,

            new Label("Giá"),
            txtGia
    );

    leftBox.setPrefWidth(350);

    // ================= RIGHT =================

    VBox rightBox = new VBox(
            15,

            new Label("Đơn vị tính"),
            txtDonVi,

            new Label("Trạng thái"),
            cboTrangThai,

            new Label("Mô tả"),
            txtMoTa,

            btnUpload,

            preview,

            btnSave
    );

    rightBox.setPrefWidth(350);

    // ================= CONTENT =================

    HBox content = new HBox(
            30,
            leftBox,
            rightBox
    );

    content.setAlignment(
            Pos.CENTER
    );

    root.getChildren().add(content);

    // ================= SCENE =================

    Scene scene =
            new Scene(root, 850, 620);

    scene.getStylesheets().add(
            getClass()
                    .getResource("/css/style.css")
                    .toExternalForm()
    );

    stage.setTitle("Thêm món ăn");

    stage.setScene(scene);

    stage.show();
}

    // ====================================================

    private VBox taoTheThongKe(
            String title,
            String value
    ) {

        Label lblTitle =
                new Label(title);

        lblTitle.setStyle("""
            -fx-font-size: 15px;
            -fx-text-fill: #8b7355;
        """);

        Label lblValue =
                new Label(value);

        lblValue.setStyle("""
            -fx-font-size: 30px;
            -fx-font-weight: bold;
            -fx-text-fill: #4b2e1e;
        """);

        VBox card =
                new VBox(
                        10,
                        lblTitle,
                        lblValue
                );

        card.setPadding(
                new Insets(20)
        );

        card.setPrefWidth(250);

        card.getStyleClass()
                .add("dashboard-card");

        return card;
    }

    // ====================================================

    public Parent getView() {

        return root;
    }
    private void hienThiFormSua(
        MonAn ma
) {

    Stage stage = new Stage();

    GridPane root = new GridPane();

root.setHgap(30);

root.setVgap(20);

root.setPadding(
        new Insets(25)
);

    root.setPadding(
            new Insets(25)
    );

    TextField txtMa =
            new TextField(
                    ma.getMaMon()
            );

    txtMa.setDisable(true);

    TextField txtTen =
            new TextField(
                    ma.getTenMon()
            );

    TextField txtGia =
            new TextField(
                    String.valueOf(
                            ma.getDonGia()
                    )
            );

    TextField txtDonVi =
            new TextField(
                    ma.getDonViTinh()
            );

    TextArea txtMoTa =
            new TextArea(
                    ma.getMoTa()
            );

    ComboBox<LoaiMon> cboLoai =
            new ComboBox<>();

    cboLoai.getItems().addAll(
            LoaiMonDAO.getAllLoaiMon()
    );

    for(
            LoaiMon lm :
            cboLoai.getItems()
    ) {

        if(
                lm.getMaLoai()
                        .equals(
                                ma.getMaLoai()
                        )
        ) {

            cboLoai.setValue(lm);
        }
    }

    ComboBox<String> cboTrangThai =
            new ComboBox<>();

    cboTrangThai.getItems().addAll(
            "Còn bán",
            "Hết"
    );

    cboTrangThai.setValue(
            ma.getTrangThai()
    );

    ImageView preview =
            new ImageView();

    preview.setFitWidth(220);

    preview.setFitHeight(150);

    final String[] path = {
            ma.getHinhAnh()
    };

    try {

        Image image =
                new Image(
                        "file:" +
                        ma.getHinhAnh()
                );

        preview.setImage(image);

    } catch(Exception e) {

        e.printStackTrace();
    }

    Button btnUpload =
            new Button("📷 Đổi ảnh");

    btnUpload.setOnAction(e -> {

        FileChooser chooser =
                new FileChooser();

        File file =
                chooser.showOpenDialog(stage);

        if(file != null) {

            path[0] =
                    file.getAbsolutePath();

            Image image =
                    new Image(
                            file.toURI()
                                    .toString()
                    );

            preview.setImage(image);
        }
    });

   Button btnSave =
        new Button(
                "💾 Lưu chỉnh sửa"
        );

btnSave.getStyleClass()
        .add("action-button");
    btnSave.setOnAction(e -> {

        try {

            MonAn monSua =
                    new MonAn(

                            txtMa.getText(),

                            txtTen.getText(),

                            cboLoai.getValue()
                                    .getMaLoai(),

                            cboLoai.getValue()
                                    .getTenLoai(),

                            Double.parseDouble(
                                    txtGia.getText()
                            ),

                            txtDonVi.getText(),

                            cboTrangThai.getValue(),

                            path[0],

                            txtMoTa.getText()
                    );

            boolean sua =

                    MonAnDAO
                            .updateMonAn(
                                    monSua
                            );

            if(sua) {

                loadCard();

                stage.close();
            }

        } catch(Exception ex) {

            ex.printStackTrace();
        }
    });

    // ================= SIZE =================
txtMa.setMaxWidth(Double.MAX_VALUE);

txtTen.setMaxWidth(Double.MAX_VALUE);

txtGia.setMaxWidth(Double.MAX_VALUE);

txtDonVi.setMaxWidth(Double.MAX_VALUE);

cboLoai.setMaxWidth(Double.MAX_VALUE);

cboTrangThai.setMaxWidth(Double.MAX_VALUE);

txtMoTa.setMaxWidth(Double.MAX_VALUE);

// ================= LEFT =================

VBox leftBox = new VBox(
        15,

        new Label("Mã món"),
        txtMa,

        new Label("Tên món"),
        txtTen,

        new Label("Loại món"),
        cboLoai,

        new Label("Giá"),
        txtGia
);

leftBox.setPrefWidth(350);

// ================= RIGHT =================

VBox rightBox = new VBox(
        15,

        new Label("Đơn vị tính"),
        txtDonVi,

        new Label("Trạng thái"),
        cboTrangThai,

        new Label("Mô tả"),
        txtMoTa,

        btnUpload,

        preview,

        btnSave
);

rightBox.setPrefWidth(450);

// ================= ROOT =================

HBox content = new HBox(
        40,
        leftBox,
        rightBox
);

content.setAlignment(
        Pos.CENTER
);

root.add(
        content,
        0,
        0
);

   Scene scene =
        new Scene(root, 900, 600);

    scene.getStylesheets().add(
            getClass()
                    .getResource("/css/style.css")
                    .toExternalForm()
    );

    stage.setScene(scene);

    stage.setTitle(
            "Sửa món ăn"
    );

    stage.show();
}
}