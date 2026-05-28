using System;
using Npgsql;

namespace MyWebAPI
{
    public class Connexion
    {
        public static NpgsqlConnection GetDbConnection()
        {
            string connectionString = "Server=localhost;Port=5432;Database=sante;User Id=postgres;Password=dragon163;";

            NpgsqlConnection connection = new NpgsqlConnection(connectionString);

            return connection;
        }
       

        public override bool Equals(object? obj)
        {
            return base.Equals(obj);
        }

        public override int GetHashCode()
        {
            return base.GetHashCode();
        }

        public override string? ToString()
        {
            return base.ToString();
        }
    }
}