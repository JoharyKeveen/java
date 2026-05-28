using Npgsql;
namespace MyWebAPI
{
    public class Personne{
        string? id;
        string? nom;
        string? prenom;
        DateTime date_naissance;
        public string Id
        {
            get { return id ?? "Valeur par défaut"; }
            set
            {
                if (value == null)
                {
                    throw new Exception("la valeur ne peut pas etre nulle");
                }
                id = value;
            }

        }
        public string Nom
        {
            get { return nom ?? "Valeur par défaut"; }
            set
            {
                if (value == null)
                {
                    throw new Exception("la valeur ne peut pas etre nulle");
                }
                nom = value;
            }
        }
        public string Prenom
        {
            get { return prenom ?? "Valeur par défaut"; }
            set
            {
                if (value == null)
                {
                    throw new Exception("la valeur ne peut pas etre nulle");
                }
                prenom = value;
            }
        }

       public DateTime Naissance
        {
            get { return date_naissance; }
            set
            {
                date_naissance = value;
            }
        }
        public Personne(string id,string name,string firstname,DateTime naissance){
            Id=id;
            Nom=name;
            Prenom=firstname;
            Naissance=naissance;
        }



        public static Personne GetPersonneByID(string Id)
        {
            NpgsqlConnection connection = Connexion.GetDbConnection();
            Personne? personne = null;

            if (connection != null)
            {
                try
                {
                    connection.Open();

                    string query = "SELECT * FROM personne WHERE id = @id;";

                    using (NpgsqlCommand command = new NpgsqlCommand(query, connection))
                    {
                        command.Parameters.AddWithValue("@id", Id);

                        using (NpgsqlDataReader reader = command.ExecuteReader())
                        {
                            if (reader.Read())
                            {
                                DateTime dateWithTime = reader.GetDateTime(3); // Obtenez la date avec heure, minutes et secondes
                                DateTime dateOnly = dateWithTime.Date;
                                personne = new Personne(reader.GetString(0),reader.GetString(1),reader.GetString(2),dateOnly);
                            }
                        }
                    }
                }
                catch (NpgsqlException ex)
                {
                    Console.WriteLine("Erreur lors de la récupération des données : " + ex.Message);
                }
                catch (Exception ex)
                {
                    Console.WriteLine("Une erreur s'est produite : " + ex.Message);
                }
                finally
                {
                    connection.Close();
                }
            }
            else
            {
                Console.WriteLine("Impossible de se connecter à la base de données.");
            }
            return personne;
        }
    }
}