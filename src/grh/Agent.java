/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package grh;

import java.time.*;
import java.time.format.DateTimeFormatter;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import model.*;

public class Agent extends VBox{
    TableView<AgeMod> table;
    ObservableList<AgeMod> liste;
    public Agent(double espace){
        super(espace);
        HBox box=new HBox(20);
        LocalDateTime dt=LocalDateTime.now();
        DateTimeFormatter df=DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm:ss");
        String time=dt.format(df);
        Label tim=new Label(time);
        tim.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        Label bien=new Label("Bienvenu Admin");
        bien.setStyle("-fx-text-fill: white; -font-weight: bold; -fx-font-family: Arial;");
        box.setStyle("-fx-background-color: #112250; -fx-text-fill: white;");
        box.setAlignment(Pos.TOP_RIGHT);
        Button but=new Button("Deconnexion");
        but.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold;");
        but.setOnMouseClicked((event)->{
            Grh.login();
            Stage stage=(Stage)but.getScene().getWindow();
            stage.close();
        });
     box.getChildren().addAll(tim,bien,but);
     box.setStyle("-fx-background-color: #112250; -fx-text-fill: white;");
     VBox vb=formulaire();
     BorderPane bp=tableau();
     TabPane pane=new TabPane();
     Tab tab1=new Tab("Ajouter Agent");
     tab1.setContent(vb);
     tab1.setClosable(false);
     Tab tab2=new Tab("Tableau des Agents");
     tab2.setClosable(false);
     tab2.setContent(bp);
     pane.getTabs().addAll(tab1,tab2);
     BorderPane bor=new BorderPane();
     bor.setTop(box);
     bor.setCenter(pane);
     this.getChildren().addAll(bor);
    }
    //formulaire
    public VBox formulaire(){
        VBox box=new VBox(12);
        Label nam=new Label("Nom ");
        TextField nom=new TextField();
        nom.setPromptText("Nom");
        nom.setMaxWidth(500);
        Label grad=new Label("Grade ");
        ComboBox gra=new ComboBox();
        gra.setMaxWidth(500);
        gra.getItems().addAll("CD","CB","ATA1","ATA2","AGA1","AGA2","Huissieur");
        Label matr=new Label("Matricule");
        TextField mat=new TextField();
        mat.setMaxWidth(500);
        mat.setPromptText("Numero matricule");
        Label se=new Label("Sexe");
        ComboBox sex=new ComboBox();
        sex.getItems().addAll("Masculin","Feminin");
        sex.setMaxWidth(500);
        Label mon=new Label("Montant");
        TextField mont=new TextField();
        mont.setPromptText("Montant payer");
        mont.setMaxWidth(500);
        Label af=new Label("Affectation ");
        TextField affe=new TextField();
        affe.setPromptText("Affectation");
        affe.setMaxWidth(500);
        Label dat=new Label("Date ");
        DatePicker da=new DatePicker();
        da.setMaxWidth(500);
        Button but=new Button("Enregistrer");
        but.setMaxWidth(450);
        but.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold;");
        but.setOnMouseClicked((event)->{
            if(nom.getText().equals("")){
                new Alert(Alert.AlertType.INFORMATION,"Veuillez saisir le nom de l'agent").showAndWait();
                nom.requestFocus();
            }else if(mat.getText().equals("")){
                new Alert(Alert.AlertType.INFORMATION,"veuillez saisir le numeri matricule").showAndWait();
                mat.requestFocus();
            }else if(mont.getText().equals("")){
                new Alert(Alert.AlertType.INFORMATION,"Veuillez saisir le saleur").showAndWait();
                mont.requestFocus();
            }else if(affe.getText().equals("")){
                new Alert(Alert.AlertType.INFORMATION,"Veuillez saisir laffectation de l'agent").showAndWait();
                affe.requestFocus();
            }else if(da.getValue().equals("")){
                new Alert(Alert.AlertType.INFORMATION,"Veuillez saisir la date à la quelle l'agent est engagé").showAndWait();
                da.requestFocus();
            }else{
               try{
                   String name=nom.getText().trim();
                   String grade=(String) gra.getValue();
                   String matricule=mat.getText().trim();
                   String sexe=(String) sex.getValue();
                   double montant=Double.parseDouble(mont.getText().trim());
                   String affectation=affe.getText().trim();
                   LocalDate  date=da.getValue();
                   AgeMod agent=new AgeMod(name,grade,matricule,sexe,montant,affectation,date);
               }catch(Exception e){
                   new Alert(Alert.AlertType.ERROR,"Veuillez la valeur entrez à l'espace de montant").showAndWait();
               }
               nom.setText("");
               gra.setValue(null);
               mat.setText("");
               sex.setValue(null);
               mont.setText("");
               affe.setText("");
               da.setValue(null);
            }
        });
        box.getChildren().addAll(nam,nom,grad,gra,matr,mat,se,sex,mon,mont,af,affe,dat,da,but);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(60,0,0,0));
        return box;
    }
    //espace du tableau
    private BorderPane tableau(){
        BorderPane box=new BorderPane();
        TextField reche=new TextField();
        reche.setPromptText("Recherche ");
        reche.setMaxWidth(300);
        HBox hb=new HBox(reche);
        hb.setAlignment(Pos.TOP_RIGHT);
        
        //tableau
        table =new TableView();
        TableColumn<AgeMod,Integer> id=new TableColumn("Num");
        id.setCellValueFactory(new PropertyValueFactory("id"));
        TableColumn<AgeMod,String> nom=new TableColumn("Nom complet");
        nom.setCellValueFactory(new PropertyValueFactory("nom"));
        nom.setMinWidth(220);
        TableColumn<AgeMod,String> grade=new TableColumn("Grade");
        grade.setCellValueFactory(new PropertyValueFactory("grade"));
        TableColumn<AgeMod,String> mat=new TableColumn("Matricule");
        mat.setCellValueFactory(new PropertyValueFactory("matricule"));
        mat.setMinWidth(150);
        TableColumn<AgeMod,String> sexe=new TableColumn("Sexe");
        sexe.setCellValueFactory(new PropertyValueFactory("sexe"));
        TableColumn<AgeMod,Double> mont=new TableColumn("Montant toucher");
        mont.setCellValueFactory(new PropertyValueFactory("montant"));
        mont.setMinWidth(180);
        TableColumn<AgeMod,String> affe=new TableColumn("Affectation");
        affe.setCellValueFactory(new PropertyValueFactory("affectation"));
        affe.setMinWidth(200);
        TableColumn<AgeMod,String> dat=new TableColumn("Date de recrutement");
        dat.setCellValueFactory(new PropertyValueFactory("date"));
        TableColumn<AgeMod,Void> but=new TableColumn("Action");
        but.setCellFactory(col->new TableCell<>(){
             private final Button supp=new Button("Modifier");
            {
             supp.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold;");
             supp.setOnMouseClicked((event)->{
                 AgeMod am=getTableView().getItems().get(getIndex());
             });
            }
            @Override
            public void updateItem(Void vide,boolean empty){
                super.updateItem(vide, empty);
                if(empty){
                  setGraphic(null);  
                }else{
                    
                }
            }
         });
        table.getColumns().addAll(id,nom,grade,mat,sexe,mont,affe,dat);
        box.setTop(hb);
        box.setCenter(table);
        return box;
    }
    //espace de modification
    private void modification(AgeMod agent){
        Stage stage=new Stage();
        stage.setTitle("Fenetre de modification des informations des agents");
        stage.initModality(Modality.APPLICATION_MODAL);
        TextField  nom=new TextField(agent.getNom());
        nom.setMaxWidth(300);
        TextField gra=new TextField(agent.getGrade());
        gra.setMaxWidth(300);
        TextField mat=new TextField(agent.getMatricule());
        mat.setMaxWidth(300);
        TextField sex=new TextField(agent.getSexe());
        sex.setMaxWidth(300);
        TextField mont=new TextField(String.valueOf(agent.getMontant()));
        mont.setMaxWidth(300);
        TextField  af=new TextField(agent.getAffectation());
        af.setMaxWidth(300);
        DatePicker dat=new DatePicker(agent.getDate());
        dat.setMaxWidth(300);
        Button but=new Button("Modifier");
        but.setStyle("-fx-background-color: #112250; -fx-text-fill: white; -fx-font-weight: bold;");
        but.setOnMouseClicked((event)->{
            agent.setNom(nom.getText().trim());
            agent.setGrade(gra.getText().trim());
            agent.setMatricule(mat.getText().trim());
            agent.setSexe(sex.getText().trim());
            agent.setMontant(Double.parseDouble(mont.getText().trim()));
            agent.setAffectation(af.getText().trim());
            agent.setDate(dat.getValue());
            table.refresh();
            stage.close();
        });
        Button an=new Button("Annuler");
        an.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold;");
        an.setOnMouseClicked(e->stage.close());
        HBox ann=new HBox(20,but,an);
        HBox name=new HBox(new Label("Nom : "),nom);
        HBox grad=new HBox(new Label("Grade : "),gra);
        HBox matr=new HBox(new Label("Matricule : "),mat);
        HBox se=new HBox(new Label("Sexe : "),sex);
        HBox mon=new HBox(new Label("Montant : "),mont);
        HBox affe=new HBox(new Label("Affectaion : "),af);
        HBox da=new HBox(new Label("Date : "),dat);
        VBox box=new VBox(12,name,grad,matr,se,mon,affe,da,ann);
        box.setPadding(new Insets(15));
        Scene scene=new Scene(box);
        stage.setScene(scene);
        stage.setHeight(400);
        stage.setWidth(350);
        stage.setResizable(false);
        stage.showAndWait();
    }
}