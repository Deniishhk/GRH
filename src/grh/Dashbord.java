/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grh;

import java.time.*;
import java.time.format.*;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class Dashbord extends VBox{
    public Dashbord(double espace){
        BorderPane pane=new BorderPane();
        //espace de par en tete
        HBox box=new HBox(10);
        LocalDateTime ld=LocalDateTime.now();
        DateTimeFormatter dt=DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm:ss");
        String tim=ld.format(dt);
        Label time=new Label(tim);
        time.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label bien=new Label("Bienvenue ");
        bien.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Button deco=new Button("Deconnexion");
        deco.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold;");
        deco.setOnMouseClicked((event)->{
            Grh.login();
           Stage stage=(Stage) deco.getScene().getWindow();
           stage.close();
        });
        box.getChildren().addAll(time,bien,deco);
        box.setAlignment(Pos.TOP_RIGHT);
        box.setStyle("-fx-background-color: #112250;-fx-text-fill: white;");
        //espace de l'affichage des rectangle
        StackPane stak=rectangle("Nombre d'Agent","200",Color.valueOf("#112250"));
        StackPane stack=rectangle("Agent présent","120",Color.GREEN);
        StackPane stac=rectangle("Agent absent","50",Color.RED);
        StackPane sta=rectangle("Agent en detachement","30",Color.BLUEVIOLET);
        HBox hb=new HBox(20);
        hb.setAlignment(Pos.CENTER);
        hb.getChildren().addAll(stak,stack,stac,sta);
        hb.setPadding(new Insets(50,0,60,0));
        HBox stat=statistique();
        pane.setTop(box);
        pane.setCenter(hb);
        this.getChildren().addAll(pane,stat);
    }
    //espace de rectangle
    private StackPane rectangle(String nom,String nombre,Color couleur){
        Rectangle recta=new Rectangle(180,110);
        recta.setArcHeight(15);
        recta.setArcWidth(15);
        recta.setFill(couleur);
        
        Text titre=new Text(nom);
        titre.setFill(Color.WHITE);
        titre.setFont(Font.font("Serif", FontWeight.BOLD,18));
        Text nbre=new Text(nombre);
        nbre.setFill(Color.WHITE);
        nbre.setFont(Font.font("Serif", FontWeight.BOLD,18));
        HBox hb=new HBox(nbre);
        hb.setPadding(new Insets(0,30,0,20));
        VBox box=new VBox(9,titre,hb);
        box.setAlignment(Pos.TOP_RIGHT);
        box.setPadding(new Insets(15,13,0,0));
        StackPane pane=new StackPane();
        pane.getChildren().addAll(recta,box);
        pane.setPadding(new Insets(0,20,0,20));
        return pane;
    }
    //espace de graphe de statistique
    private HBox statistique(){
        HBox box=new HBox(10);
        CategoryAxis cat=new CategoryAxis();
        NumberAxis nbre=new NumberAxis();
        BarChart<String,Number> bar=new BarChart<>(cat,nbre);
        bar.setTitle("Nombre des Présences");
        //series des données
        XYChart.Series<String,Number> serie=new XYChart.Series<>();
        serie.setName("Présences");
        bar.getData().add(serie);
        //espace de couleur
        for(XYChart.Data<String,Number> don :serie.getData()){
            Node node=don.getNode();
            if(node != null){
               node.setStyle("-fx-background-color: BLUEVIOLET;");
            }
        }
        //deuxieme espace de stat
        CategoryAxis cate=new CategoryAxis();
        NumberAxis num=new NumberAxis();
        AreaChart<String,Number> area=new AreaChart<>(cate,num);
        area.setTitle("Nombre des agents en activite");
        //espace de series de données
        XYChart.Series<String,Number> series=new XYChart.Series<>();
        series.setName("Activités");
        area.getData().add(series);
        //espace de couleur
        for(XYChart.Data<String,Number> donne:series.getData()){
            Node nod=donne.getNode();
            if(nod !=null){
                nod.setStyle("-fx-background-color: red;");
            }
        }
        box.getChildren().addAll(bar,area);
        box.setStyle("-fx-background-color: white;");
        box.setPadding(new Insets(20,20,20,20));
        return box;
    }
    //espace de l'image
    private ImageView image(String img){
        ImageView imag=new ImageView(getClass().getResource(img).toExternalForm());
        imag.setFitHeight(40);
        imag.setFitWidth(40);
        return imag;
    }
}