/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Connex;

/**
 *
 * @author USER
 */
import Foncier.Aff;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author USER
 */
public class Connexion {
    public static Connection getConnection(){
        Connection conn=null;
                String url = "jdbc:mysql://localhost:3306/foncier";
        String utilisateur = "root";
        String motDePasse = "root";
        String retour="null";
        try {
           Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Aff.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
           conn = DriverManager.getConnection(url, utilisateur, motDePasse);
        } catch (SQLException ex) {
            Logger.getLogger(Aff.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
        return conn;
    }
}

