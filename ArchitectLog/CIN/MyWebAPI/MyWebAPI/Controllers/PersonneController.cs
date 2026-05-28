using Microsoft.AspNetCore.Mvc;
using MyWebAPI;
using Microsoft.AspNetCore.Cors;

namespace MyWebAPI.Controllers
{
    [ApiController]
    [Route("api/personne")]
    public class PersonneController : ControllerBase
    {
        
        [HttpGet("{id}")]
        public IActionResult Get(string id)
        {

            
            Personne personne = Personne.GetPersonneByID(id.Substring(1, id.Length - 2));

            Console.WriteLine(id.Substring(1, id.Length - 2));
            
            
            if (personne != null)
            {
                return Ok(personne);
            }
            else
            {
                return NotFound();
            }
        }

        // Vous pouvez ajouter d'autres méthodes pour les opérations CRUD ici.

        // Par exemple, une méthode POST pour ajouter une nouvelle personne :
        [HttpPost]
        public IActionResult Post([FromBody] Personne personne)
        {
            if (personne == null)
            {
                return BadRequest(); // Retourne une réponse HTTP 400 Bad Request si la personne est nulle.
            }

            // Logique pour ajouter la personne à la base de données
            // ...

            return CreatedAtAction("Get", new { id = personne.Id }, personne);
            // Retourne une réponse HTTP 201 Created avec un en-tête Location pour indiquer où trouver la ressource créée.
        }

        // Vous pouvez également ajouter d'autres méthodes pour les opérations CRUD telles que PUT, DELETE, etc.
    }
}