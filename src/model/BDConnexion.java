/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.*;
import javafx.scene.control.*;
/**
 *
 * @author itel
 */
public class BDConnexion {
    ResultSet rs=null;
    Connection con;
    PreparedStatement ps;
    Statement stm=null;
    public Connection connexion(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            //con=DriverManager.getConnection(url, user, password);
        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Erreur : "+e.getLocalizedMessage()).showAndWait();
        }
        return con;
    }
    public  void enregistrer(String sql){
        connexion();
        try{
            ps=con.prepareStatement(sql);
            ps.executeUpdate();
            new Alert(Alert.AlertType.INFORMATION,"Enregistremet reussi!").showAndWait();
        }catch(Exception e){
            new Alert(Alert.AlertType.ERROR,"Erreur : "+e.getLocalizedMessage()).showAndWait();
        }
    }
}
