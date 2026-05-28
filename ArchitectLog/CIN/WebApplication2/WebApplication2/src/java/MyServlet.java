import Finance.EjbFinance;
import Foncier.EjbFoncier;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/MyServlet")
public class MyServlet extends HttpServlet {

    @EJB
    private EjbFinance argent; 
    @EJB
    private EjbFoncier terrain;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MyServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Résultat de l'EJB :</h1>");
            out.println("<p>");
            out.println(argent.hello());
            // Récupérez l'ID à partir de l'attribut de session
            HttpSession session = request.getSession();
            String id = (String) session.getAttribute("id");

            // Appelez les méthodes de vos EJB en utilisant l'ID
            if (id != null) {
                out.println("ID : " + id);
                out.println("Résultat de getTerrain : " + terrain.getTerrain(id).getSuperficie());
                out.println("Solde de getBanqueByID : " + argent.getBanqueByID(id).getSolde());
            } else {
                out.println("Aucun ID n'est disponible.");
            }
          
            out.println("</p>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
