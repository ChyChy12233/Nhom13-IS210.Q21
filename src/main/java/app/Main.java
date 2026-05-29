package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.LoginUI;
import util.DBConnection;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        LoginUI loginUI = new LoginUI(primaryStage);

        Scene scene = new Scene(
                loginUI.getView(),
                900,
                600
        );

        // Load CSS
        scene.getStylesheets().add(
                getClass()
                .getResource("/css/style.css")
                .toExternalForm()
        );

        primaryStage.setTitle("Hệ Thống Quản Lý Quán Ăn");

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    public static void main(String[] args) {
            System.out.println(
    DBConnection.getConnection()
);

        launch(args);

    }
    
}