package adc.authors.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response.Status;

import adc.authors.resources.data.Author;

public class DBLayer {
	private final String INSERT_AUTHOR = "insert into authors (firstName, middleName, lastName, yearBorn, yearDeath) values (?, ?, ?, ?, ?)";
	private final String GET_AUTHOR_ID_MIDDLE_NAME = "select id from authors where firstName = ? and lastName = ? and middleName = ?";
	private final String GET_AUTHOR_ID_NO_MIDDLE_NAME = "select id from authors where firstName = ? and lastName = ?";
	private final String GET_AUTHOR_BY_ID = "select * from authors where id = ?";
	private final String UPDATE_AUTHOR = "update authors set firstName=?, middleName=?, lastName=?, yearBorn=?, yearDeath=? where id=?";
	private final String DELETE_AUTHOR = "delete from authors where id=?";
	private final String SELECT_ALL_AUTHORS = "select * from authors";

	private Connection conn;

	public DBLayer() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		conn = DriverManager.getConnection(
				"jdbc:mysql://" + Constants.DBHOSTNAME + ":" + Constants.DBPORT + "/" + Constants.DBNAME,
				Constants.DBUSER, Constants.DBPASSWORD);
	}

	public int createAuthor(Author auth) {
		try {
			conn.beginRequest();
			PreparedStatement stm = conn.prepareStatement(INSERT_AUTHOR);
			stm.setString(1, auth.getFirstName());
			stm.setString(2, auth.getMiddleName());
			stm.setString(3, auth.getLastName());
			stm.setInt(4, auth.getYearBorn());
			stm.setInt(5, auth.getYearDeath());

			stm.execute();

			stm = conn.prepareStatement(
					auth.getMiddleName() != null ? GET_AUTHOR_ID_MIDDLE_NAME : GET_AUTHOR_ID_NO_MIDDLE_NAME);
			stm.setString(1, auth.getFirstName());
			stm.setString(2, auth.getLastName());
			if (auth.getMiddleName() != null)
				stm.setString(3, auth.getMiddleName());
			stm.execute();

			// System.err.println(stm.toString());

			ResultSet rs = stm.getResultSet();
			rs.next();
			int id = rs.getInt("id");
			return id;
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebApplicationException(e, Status.CONFLICT);
		}

	}

	public Author getAuthor(int id) {
		try {
			PreparedStatement stm = conn.prepareStatement(GET_AUTHOR_BY_ID);
			stm.setInt(1, id);
			stm.execute();
			ResultSet rs = stm.getResultSet();
			if (rs.next()) {		
				Author a = new Author(rs.getString("firstName"), rs.getString("middleName"), rs.getString("lastName"),
						rs.getInt("yearBorn"), rs.getInt("yearDeath"));
				// conn.close();
				return a;

			} else {
				throw new WebApplicationException(Status.NOT_FOUND);
			}

		} catch (WebApplicationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebApplicationException(e, Status.CONFLICT);
		}
	}

	public void updateAuthor(int id, Author auth) {
		Author a = this.getAuthor(id);
		a.update(auth);

		try {
			conn.setAutoCommit(false);
			// conn.beginRequest();
			PreparedStatement stm = conn.prepareStatement(UPDATE_AUTHOR);
			stm.setString(1, a.getFirstName());
			stm.setString(2, a.getMiddleName());
			stm.setString(3, a.getLastName());
			stm.setInt(4, a.getYearBorn());
			stm.setInt(5, a.getYearDeath());
			stm.setInt(6, id);
			stm.execute();
			conn.commit();

			if (stm.getUpdateCount() == 0)
				throw new WebApplicationException(Status.NOT_FOUND);
		} catch (WebApplicationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebApplicationException(e, Status.CONFLICT);
		}

	}

	public void deleteAuthor(int id) {
		try {	
			conn.setAutoCommit(false);
			// conn.beginRequest();
			PreparedStatement stm = conn.prepareStatement(DELETE_AUTHOR);
			stm.setInt(1, id);

			if (stm.executeUpdate() == 0) {
				conn.rollback();
				throw new WebApplicationException(Status.NOT_FOUND);
			} else {
				conn.commit();
			}
				
		} catch (WebApplicationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new WebApplicationException(e, Status.CONFLICT);
		}

	}

	public Collection<Author> listAllAuthors() {
		Collection<Author> authors = new ArrayList<Author>();

		try {
			PreparedStatement stm = conn.prepareStatement(SELECT_ALL_AUTHORS);
			stm.execute();
			ResultSet rs = stm.getResultSet();
			while (rs.next()) {
				authors.add(new Author(rs.getInt("id"), rs.getString("firstName"), rs.getString("middleName"),
						rs.getString("lastName"), rs.getInt("yearBorn"), rs.getInt("yearDeath")));

			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new WebApplicationException(e, Status.SERVICE_UNAVAILABLE);
		}
		return authors;
	}
}

