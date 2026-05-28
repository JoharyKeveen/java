/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Foncier;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.Stateless;

/**
 *
 * @author USER
 */
@Stateless
public class Aff implements EjbFoncier{

    @Override
    public String sendmessage() {
        String url = "jdbc:mysql://localhost:3306/test";
        String utilisateur = "root";
        String motDePasse = "root";
        String retour="null";
        try {
           Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Aff.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            Connection connex = DriverManager.getConnection(url, utilisateur, motDePasse);
            retour=connex+" ";
        } catch (SQLException ex) {
            Logger.getLogger(Aff.class.getName()).log(Level.SEVERE, null, ex);
            retour=ex+"";
        }

       return retour; //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Terrains getTerrain(String Id) {
       return Terrains.getTerrainByID(Id); //To change body of generated methods, choose Tools | Templates.
    }
    
}
