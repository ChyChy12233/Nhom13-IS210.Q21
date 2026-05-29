package ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

public class HoaDonUI {

    private BorderPane root;

    public HoaDonUI() {
        root = new BorderPane();

        Label lbl = new Label("QUẢN LÝ HÓA ĐƠN");
        lbl.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        root.setTop(lbl);
    }

    public Parent getView() {
        return root;
    }
}