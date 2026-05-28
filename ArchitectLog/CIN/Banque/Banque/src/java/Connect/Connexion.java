/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Connect;

import Finance.Main;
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
         Connection connection = null;
        String result = "error"; // Message par défaut en cas d'échec de la connexion

        try {
            // Chargez le pilote JDBC SQLite.
            Class.forName("org.sqlite.JDBC");

            // Établissez une connexion à la base de données SQLite.
            connection = DriverManager.getConnection("jdbc:sqlite:F:\\sqlite-tools-win32-x86-3170000\\financier.db");

            // Si la connexion réussit, mettez à jour le message de résultat.
            result = "Connected to database: " + connection.toString();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
            result = ex + " kozy ve";
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }
        return connection;
        
    }
}
