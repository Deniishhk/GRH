/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grh;

import java.time.*;
import java.time.format.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import model.AgeMod;

public class Presence extends BorderPane{
    public Presence(){
        //bare de l'en tete
        HBox box=new HBox(15);
        LocalDateTime ldt=LocalDateTime.now();
        DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm:ss");
        String time=ldt.format(dtf);
        Label tim=new Label(time);
        tim.setStyle("-fx-text-fill: white;-fx-font-weight: bold;");
        Label bien=new Label("Bienvenue ");
        bien.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Button but=new Button("Deconnexion");
        but.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold;");
        but.setOnMouseClicked((event)->{
            Grh.login();
            Stage stage=(Stage) getScene().getWindow();
            stage.close();
        });
        box.setAlignment(Pos.TOP_RIGHT);
        box.setStyle("-fx-background-color: #112250;-fx-text-fill: white;");
        box.getChildren().addAll(tim,bien,but);
        BorderPane pane=presence();
        //espace d'affichage de layout ou organisateur et leurs contenus
        this.setTop(box);
        this.setCenter(pane);
    }
    //espace de liste de presence
    private BorderPane presence(){
        BorderPane pane=new BorderPane();
        HBox box=new HBox(20);
        box.setPadding(new Insets(20,0,20,0));
        box.setAlignment(Pos.CENTER);
        Button scan=new Button("Scanner les QR Code");
        scan.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold;");
        scan.setMaxWidth(200);
        Button arr=new Button("Stop scanner");
        arr.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold");
        arr.setMaxWidth(200);
        box.getChildren().addAll(scan,arr);
        TableView<AgeMod> tab=new TableView();
        TableColumn<AgeMod,Integer> id=new TableColumn("N°");
        id.setCellValueFactory(new PropertyValueFactory("id"));
        id.setMinWidth(100);
        TableColumn<AgeMod,String> nom=new TableColumn("Nom");
        nom.setCellValueFactory(new PropertyValueFactory("nom"));
        nom.setMinWidth(230);
        LocalDate today=LocalDate.now();
        DateTimeFormatter date=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        TableColumn<AgeMod,String> pres=new TableColumn(today.format(date));
        pres.setCellValueFactory(new PropertyValueFactory("presence"));
        tab.getColumns().addAll(id,nom,pres);
        pane.setCenter(tab);
        pane.setTop(box);
        return pane;
    }
}