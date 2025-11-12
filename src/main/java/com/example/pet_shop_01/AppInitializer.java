package com.example.pet_shop_01;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class AppInitializer extends Application {
 @Override
 public void start(Stage primaryStage) throws Exception {
  Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));
  primaryStage.setScene(new Scene(root));
  primaryStage.centerOnScreen();
  primaryStage.setTitle("Pet Shop Management System");
  primaryStage.setResizable(false);
  primaryStage.show();
 }

 public static void main(String[] args) {
  launch(args);
 }
}

