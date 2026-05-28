using Npgsql;
namespace MyWebAPI
{
    public class Sante{
        string? id;
        string[] antecedents;
        string[] allergies;
  

        public string Id{
            get{ return id ?? "Valeur par défaut"; }
            set{
                if(value==null){
                    throw new Exception("la valeur ne peut pas etre nulle");
                }
                id = value;
             }
             
        }

        public string[] Antecedents{
            get{ return antecedents; }
            set{
                if (value == null)
                {
                    throw new Exception("la valeur ne peut pas etre nulle");
                }
                antecedents = value;
            }
        }
        public string[] Allergies{
            get{ return allergies; }
            set{
                if (value == null)
                {
                    throw new Exception("la valeur ne peut pas etre nulle");
                }
                allergies = value;
            }
        } 

        public Sante(string pers,string[] ant,string[] all){
            Id=pers;
            Antecedents=ant;
            Allergies=all;
        }

        public static string[] getAntecedents(string id){
             NpgsqlConnection connection = Connexion.GetDbConnection();
            List<string> antecedents= new List<string>();

            if (connection != null)
            {
                try
                {
                    connection.Open();

                    string query = "SELECT antecedent_type FROM antecedents WHERE idpers = @id;";

                    using (NpgsqlCommand command = new NpgsqlCommand(query, connection))
                    {
                        command.Parameters.AddWithValue("@id", id);

                        using (NpgsqlDataReader reader = command.ExecuteReader())
                        {
                            if (reader.Read())
                            {
                                 string data = reader.GetString(0); // Assurez-vous d'adapter l'index en fonction de votre requête
                                antecedents.Add(data);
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
             return antecedents.ToArray();
 
        }

        public static string[] getAllergies(string id){
            NpgsqlConnection connection = Connexion.GetDbConnection();
            List<string> allergies= new List<string>();

            if (connection != null)
            {
                try
                {
                    connection.Open();

                    string query = "SELECT allergies FROM info WHERE id = @id;";

                    using (NpgsqlCommand command = new NpgsqlCommand(query, connection))
                    {
                        command.Parameters.AddWithValue("@id", id);

                        using (NpgsqlDataReader reader = command.ExecuteReader())
                        {
                            if (reader.Read())
                            {
                                 string data = reader.GetString(0); // Assurez-vous d'adapter l'index en fonction de votre requête
                                allergies.Add(data);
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
             return allergies.ToArray();
 
        }

        public static Sante getSanteById(string id){
            string[] antecedents=getAntecedents(id);
            string[] allergies=getAllergies(id);
            Sante s=new Sante(id,antecedents,allergies);
            return s;
        }
        
    }
}