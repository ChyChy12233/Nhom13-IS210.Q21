package ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

public class BanAnUI {

    private BorderPane root;

    public BanAnUI() {
        root = new BorderPane();

        Label lbl = new Label("QUẢN LÝ BÀN ĂN");
        lbl.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        root.setTop(lbl);
    }

    public Parent getView() {
        return root;
    }
}