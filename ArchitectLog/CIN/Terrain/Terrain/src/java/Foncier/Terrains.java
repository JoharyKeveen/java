/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Foncier;

import Connex.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author USER
 */
public class Terrains {
    
    String idpers;
    String nom_terrain;
    double superficie;
    
    public String getIdpers(){
        return this.idpers;
    }
    
    public void setIdpers(String id){
        this.idpers=id;
    }
    
    public String getNomTerrain(){
        return this.nom_terrain;
    }
    
    public void setNomTerrain(String nom){
        this.nom_terrain=nom;
    }
    
    public double getSuperficie(){
        return this.superficie;
    }
    
    public void setSuperficie(double sup){
        this.superficie=sup;
    }
    
    public Terrains(String id,String terrain,double sup){
        this.setIdpers(id);
        this.setNomTerrain(terrain);
        this.setSuperficie(sup);
    }
    
    public static Terrains getTerrainByID(String Id){
        Connection c=Connexion.getConnection();
        try {
            // Établir une connexion à la base de données
  
            // Écrire une requête SQL
            String sql = "SELECT * FROM propriete WHERE idpers = ?";

            // Créer une PreparedStatement
            PreparedStatement preparedStatement = c.prepareStatement(sql);
            preparedStatement.setString(1, Id);

            // Exécuter la requête
            ResultSet resultSet = preparedStatement.executeQuery();

            // Initialiser un objet Banque
            Terrains t= null;

            // Parcourir les résultats
            if (resultSet.next()) {
                String id = resultSet.getString("idpers");
                String nom = resultSet.getString("terrain");
                double sup = resultSet.getDouble("superficie");
                

                // Créer un objet Banque
                t = new Terrains(id,nom,sup);
            }

            // Fermer la connexion
            resultSet.close();
            preparedStatement.close();
            c.close();

            return t; // Renvoie l'objet Banque trouvé ou null s'il n'existe pas
        } catch (Exception e) {
            e.printStackTrace();
            return null; // En cas d'erreur, renvoyer null
        }

    } 
}
