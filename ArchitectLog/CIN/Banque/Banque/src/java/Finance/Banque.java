/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Finance;

import Connect.Connexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author USER
 */
public class Banque {
    String idpers;
    double solde;
    String nom_banque;
    
    public String getIdpers(){
        return this.idpers;
    }
    
    public void setIdpers(String pers){
        this.idpers=pers;
    }
    
    public double getSolde(){
        return this.solde;
    }
    
    public void setSolde(double argent){
        this.solde=argent;
    }
    
        public String getNomBanque(){
        return this.nom_banque;
    }
    
    public void setNomBanque(String banque){
        this.nom_banque=banque;
    }
    
    public Banque(String pers,double argent,String Nom){
        this.setIdpers(pers);
        this.setSolde(argent);
        this.setNomBanque(Nom);
    }
    
    
      public static Banque getSoldeById(String Id) {
          Connection c=Connexion.getConnection();
        try {
            // Établir une connexion à la base de données
  
            // Écrire une requête SQL
            String sql = "SELECT * FROM banque WHERE idpers = ?";

            // Créer une PreparedStatement
            PreparedStatement preparedStatement = c.prepareStatement(sql);
            preparedStatement.setString(1, Id);

            // Exécuter la requête
            ResultSet resultSet = preparedStatement.executeQuery();

            // Initialiser un objet Banque
            Banque banque = null;

            // Parcourir les résultats
            if (resultSet.next()) {
                String id = resultSet.getString("idpers");
                double solde = resultSet.getDouble("solde");
                String nom = resultSet.getString("banque");

                // Créer un objet Banque
                banque = new Banque(id, solde,nom);
            }

            // Fermer la connexion
            resultSet.close();
            preparedStatement.close();
            c.close();

            return banque; // Renvoie l'objet Banque trouvé ou null s'il n'existe pas
        } catch (Exception e) {
            e.printStackTrace();
            return null; // En cas d'erreur, renvoyer null
        }
    }
    
    public static String getConnection(){
        Connection c=Connexion.getConnection();
        return c+"";
    }
}
