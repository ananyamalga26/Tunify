package com.tunify.fx;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
/* JavaFX Menu Demo */
public class FXMenu extends Application{
 @Override public void start(Stage st){
  MenuBar mb=new MenuBar();
  Menu file=new Menu("File");
  file.getItems().add(new MenuItem("Exit"));
  mb.getMenus().add(file);
  st.setScene(new Scene(new VBox(mb),300,200));
  st.show();
 }
}
