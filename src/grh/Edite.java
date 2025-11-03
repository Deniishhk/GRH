/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grh;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.*;

public class Edite{
    public Edite(){
        Stage stage=new Stage();
        stage.setTitle("Worknest");
        SplitPane pane=new SplitPane();
        //partie gauche
        VBox box=new VBox();
        box.setStyle("-fx-background-color: #112250; -fx-text-fill: white;");
        box.setMaxWidth(230);
        box.setMinHeight(100);
        ImageView img=new ImageView(getClass().getResource("").toExternalForm());
        img.setFitHeight(70);
        img.setFitWidth(70);
        Label tit=new Label("Worknest");
        tit.setFont(Font.font("Serif", FontWeight.BOLD, 25));
        tit.setStyle("-fx-text-fill: white;");
        tit.setPadding(new Insets(20,15,15,50));
        Label bien=new Label("Bienvenue ");
        bien.setFont(Font.font("Serif", FontWeight.LIGHT, 15));
        bien.setStyle("-fx-text-fill: white;");
        HBox hb=new HBox(image("/image/pers.png"),bien);
        hb.setPadding(new Insets(15,15,15,30));
        Button dash=new Button("Dashbord");
        dash.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
        dash.setGraphic(image("/image/dash.png"));
        dash.setMaxWidth(230);
        Button ag=new Button("Agent");
        ag.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
        ag.setGraphic(image("/image/add.png"));
        ag.setMaxWidth(230);
        Button pre=new Button("Présence");
        pre.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
        pre.setGraphic(image(""));
        box.getChildren().addAll(img,tit,hb,dash,ag,pre);
        //partie droite
        StackPane pa=new StackPane();
        pa.getChildren().add(new DashBordBu(30));
        //espace des action des buttons
        dash.setOnMouseClicked((event)->{
            pa.getChildren().clear();
            pa.getChildren().add(new DashBordBu(30));
            dash.setStyle("-fx-background-color: #181823; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 16px; -fx-font-size: 15px;");
            ag.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
            pre.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
        });
        ag.setOnMouseClicked((event)->{
            pa.getChildren().clear();
            pa.getChildren().add(new Agent(10));
            ag.setStyle("-fx-background-color: #181823; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 16px; -fx-font-size: 15px;");
            dash.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
            pre.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
        });
        pre.setOnMouseClicked((event)->{
            pa.getChildren().clear();
            pa.getChildren().add(new Presence());
           pre.setStyle("-fx-background-color: #181823; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 16px; -fx-font-size: 15px;");
           dash.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
           ag.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12px;");
        });
        pane.getItems().addAll(box,pa);
        pane.setDividerPosition(0, 3);
        Scene scene=new Scene(pane);
        stage.setScene(scene);
        stage.setWidth(1100);
        stage.setHeight(600);
        stage.show();
    }
    //espace des images
    private ImageView image(String img){
        ImageView im=new ImageView(getClass().getResource(img).toExternalForm());
        im.setFitHeight(20);
        im.setFitWidth(20);
        return im;
    }
}