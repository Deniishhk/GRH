/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grh;

import javafx.application.Application;
import javafx.event.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.*;

/**
 *
 * @author itel
 */
public class Grh extends Application {
    Stage stage=new Stage();
    @Override
    public void start(Stage primaryStage) {
       stage=primaryStage;
       login();
    }
    //la methode de gestion de connexion
    public static void login(){
        Stage fenetre=new Stage();
        //espace à gauche
        VBox box=new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setPrefWidth(280);
        box.setStyle("-fx-background-color: #112250; -fx-text-fill: white;");
        Label bien=new Label("Bienvenue sur\n  Worknest");
        bien.setFont(Font.font("Serif", FontWeight.BOLD, FontPosture.REGULAR,25));
        bien.setStyle("-fx-text-fill: white;");
        box.getChildren().addAll(bien);
        //espace à droite
        VBox vb=new VBox(25);
        vb.setAlignment(Pos.CENTER);
        vb.setPadding(new Insets(0,25,0,55));
        Label la=new Label("Login account");
        la.setPadding(new Insets(35,0,0,0));
        la.setFont(Font.font("Serif", FontWeight.BOLD, FontPosture.REGULAR,30));
        TextField nom=new TextField();
        nom.setPromptText("Nom ou matricule");
        PasswordField mot=new PasswordField();
        mot.setPromptText("Mot de passe");
        Button but=new Button("Se connecter");
        but.setStyle("-fx-text-fill: white; -fx-background-color: #112250;");
        but.setMaxWidth(160);
        vb.getChildren().addAll(la,nom,mot,but);
        //espace des actions ou controleur du button
        but.setOnMouseClicked((event)->{
            if(nom.getText().equals("")){
                new Alert(Alert.AlertType.INFORMATION,"veuillez entrez votre nom").showAndWait();
                nom.requestFocus();
            }else if(mot.getText().equals("")){
                new Alert(Alert.AlertType.INFORMATION,"Veuillez entrez votre mot de passe").showAndWait();
                mot.requestFocus();
            }else{
            String name=nom.getText().trim();
            String passe=mot.getText().trim();
            new Edite();
            fenetre.close();
            }
        });
        
      //espace de scene
      HBox pane=new HBox(box,vb);
      Scene scene=new Scene(pane);
      fenetre.setScene(scene);
      fenetre.setHeight(480);
      fenetre.setWidth(600);
      fenetre.setTitle("Worknest");
      fenetre.setResizable(false);
      fenetre.show();
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
