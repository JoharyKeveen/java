<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="Dotnet.WebServiceClient" %> <!-- Importez le package contenant WebServiceClient -->
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ma page JSP avec Web Service</title>
    <!-- Ajoutez les liens vers Bootstrap CSS pour le mode clair -->
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <!-- Ajoutez le lien vers votre fichier SCSS pour le mode clair -->
    <link rel="stylesheet" type="text/css" href="light.scss">
    <link rel="stylesheet" type="text/css" href="light.scss">

    <!-- JavaScript pour basculer entre les modes sombre et clair -->
    <script>
        function toggleDarkMode() {
            const body = document.body;
            body.classList.toggle("dark-mode");

            // Modifiez les liens CSS en fonction du mode choisi
            const styleLink = document.querySelector("link[href='light.scss']");
            if (styleLink) {
                styleLink.href = body.classList.contains("dark-mode") ? "dark.scss" : "light.scss";
            }
        }
    </script>
</head>
<body>
    <div class="container">
         <div class="row justify-content-center align-items-center min-vh-100">

            <div class="col-md-6">
                <h1>Contenu de ma page JSP avec Web Service</h1>

                <h2 id="formulaire">Entrer l'id :</h2>

                <form method="GET" action="" class="mb-4">
                    <div class="form-group">
                        <label for="id">ID :</label>
                        <input type="text" class="form-control" id="id" name="id" required>
                    </div>
                    <button type="submit" class="btn btn-primary">Rechercher</button>
                </form>
            </div>
            <div class="col-md-2">
                <!-- Bouton de bascule entre le mode sombre et clair -->
                <button class="btn btn-secondary" onclick="toggleDarkMode()">Mode Sombre</button>
            </div>
        </div>

        <hr>

        <%
            String id = request.getParameter("id");
            String webServiceData = null;
            String error = null;
            String santedata = null;

            if (id != null && !id.isEmpty()) {
                // Si un ID est saisi, stockez-le dans un attribut de session
                HttpSession sess = request.getSession();
                sess.setAttribute("id", id);

                // Appelez le service web pour obtenir des données
                webServiceData = WebServiceClient.fetchDataFromWebService(id);
                santedata = WebServiceClient.GetSante(id);
                if (webServiceData == null) {
                    error = "Échec de la récupération des données depuis le service web.";
                }
            }
        %>

        <h2>Résultat :</h2>

        <div class="card">
            <div class="card-body">
                <%-- Si des données sont disponibles, affichez-les --%>
                <%
                    if (webServiceData != null) {
                %>
                    <p class="card-text">Données récupérées depuis le service web :</p>
                    <p class="card-text"><%= webServiceData %></p>
                    <p class="card-text"><%= santedata %></p>
                <%
                    } else if (error != null) {
                %>
                    <p class="card-text"><%= error %></p>
                <%
                    }
                %>
            </div>
        </div>

        <hr>

        <h2>Contenu de ma page JSP</h2>

        <jsp:include page="/MyServlet" />
    </div>

    <!-- Ajoutez le lien vers Bootstrap JavaScript et jQuery (nécessaires pour certains composants Bootstrap) -->
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.16.0/umd/popper.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
