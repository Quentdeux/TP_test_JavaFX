package org.example.javafx_test;

import Client.ClientPanel;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class MainGui extends Application  {

    @Override
    public void start(Stage stage) throws Exception {
        ClientPanel clientPanel = new ClientPanel();
        Group root = new Group();
        root.getChildren().add(clientPanel);
        Scene scene = new Scene(root, 600, 500);
        stage.setTitle("Mon application");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(MainGui.class, args);
    }
}
