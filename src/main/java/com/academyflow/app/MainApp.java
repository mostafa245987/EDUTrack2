package com.academyflow.app;

import com.academyflow.sockets.NotificationServer;
import com.academyflow.threads.ThreadHeuristicsManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialize Background Systems
        ThreadHeuristicsManager.rebalanceThreadHeuristics();
        new NotificationServer().start();
        
        // Initialize Database
        com.academyflow.database.DatabaseManager.getInstance();
        // com.academyflow.utils.SampleData.initialize(); // Removed because it inserts hardcoded students
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        Parent root = loader.load();
        
        primaryStage.setTitle("Academy Flow ERP - Login");
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
