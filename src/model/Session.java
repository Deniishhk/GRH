/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author itel
 */
public class Session {
    private static String nom;
    private static String role;
    private static String password;
    public static void ouvertureSession(String name,String rol){
        nom=name;
        role=rol;
    }
    public static void getPasse(String name,String pass){
        nom=name;
        password=pass;
    }
    public static String getNom(){
        return nom;
    }
    public static String getRole(){
        return role;
    }
    public static String getPassword(){
        return password;
    }
    public static void fermerSession(){
        nom=null;
        role=null;
    }
}
