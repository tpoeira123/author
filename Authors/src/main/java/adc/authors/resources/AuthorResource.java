package adc.authors.resources;

import java.util.Collection;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response.Status;

import adc.authors.db.DBLayer;
import adc.authors.resources.data.Author;

@Path("/author")
public class AuthorResource {
	
/**
* Register a new author in the system* @param auth representation of the author to be created;
	 * @return the id associated to the newly created author on success
	 */
@POST
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
//@Path("/") //This annotation is unnecessary when the path to the end point is /
public int registerAuthor(Author auth) {
if(! Author.isValid(auth) ) 
	throw new WebApplicationException(Status.BAD_REQUEST);
try {
	return new DBLayer().createAuthor(auth);
} catch (WebApplicationException ex) {
		throw ex;
} catch (Exception e) {
		throw new WebApplicationException(Status.INTERNAL_SERVER_ERROR);
}
		
}
	
@GET
@Path("/{id}")
@Produces(MediaType.APPLICATION_JSON)
public Author getAuthor(@PathParam("id") int id) {
try {
	return new DBLayer().getAuthor(id);
} catch (WebApplicationException ex) {
	throw ex;
} catch (Exception e) {
	throw new WebApplicationException(Status.INTERNAL_SERVER_ERROR);
}
}

@PUT
@Path("/{id}")
@Consumes(MediaType.APPLICATION_JSON)
public void updateAuthor(@PathParam("id") int id, Author auth) {
try {
	new DBLayer().updateAuthor(id, auth);
} catch (WebApplicationException ex) {
	throw ex;
} catch (Exception e) {
	throw new WebApplicationException(Status.INTERNAL_SERVER_ERROR);
}
}

	@DELETE
	@Path("/{id}")
	public void deleteAuthor(@PathParam("id") int id) {
		try {
			new DBLayer().deleteAuthor(id);
		} catch (WebApplicationException ex) {
			throw ex;
		} catch (Exception e) {
			throw new WebApplicationException(Status.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GET
	//@Path("/")
	@Produces(MediaType.APPLICATION_JSON)
	public Collection<Author> listAllAuthors() {
		try { 
			return new DBLayer().listAllAuthors();
		} catch (WebApplicationException ex) {
			throw ex;
		} catch (Exception e) {
			throw new WebApplicationException(Status.INTERNAL_SERVER_ERROR);
		}
	}
}
