/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Dotnet;

/**
 *
 * @author USER
 */
    import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/WebServiceClient")
public class WebServiceClient extends HttpServlet{

    public static String fetchDataFromWebService(String id) {
        try {
            String idpers="F0002";
            URL url = new URL("http://localhost:5065/api/personne/{"+id+"}"); // Remplacez par l'URL de votre web service
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            
            // Configurez les paramètres de la requête
            conn.setRequestMethod("GET");
            
            StringBuilder response;
            try ( // Lisez la réponse
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }
            
            // Fermez la connexion
            conn.disconnect();
            
            return response.toString();
        } catch (IOException e) {
        }
        
        return null;
    }
    
        public static String GetSante(String id) {
        try {
            String idpers="F0002";
            URL url = new URL("http://localhost:5065/api/sante/{"+id+"}"); // Remplacez par l'URL de votre web service
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            
            // Configurez les paramètres de la requête
            conn.setRequestMethod("GET");
            
            StringBuilder response;     
            try ( // Lisez la réponse
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }
            
            // Fermez la connexion
            conn.disconnect();
            
            return response.toString();
        } catch (IOException e) {
        }
        
        return null;
    }
    
       protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Code pour gérer la requête GET
        String id = request.getParameter("id");
        
        if (id != null && !id.isEmpty()) {
            //String webServiceData = fetchDataFromWebService(id);
            if (id != null) {
                request.setAttribute("webServiceData", id);
                request.setAttribute("santedata",id);
            } else {
                request.setAttribute("error", "Échec de la récupération des données depuis le service web.");
            }
        }

        request.getRequestDispatcher("/maPage.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Code pour gérer la requête POST
        // Vous pouvez également placer ici le code pour gérer la soumission du formulaire.
    }
}