package edu.jsp.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import edu.jsp.entity.Movie;

public class Repository {

	static Connection con = null;

	public static Connection getConnection() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batchm10", "root", "sql123");

		} catch (Exception e) {
			e.printStackTrace();
		}

		return con;
	}

	public List<Movie> fetchAll() {

		List<Movie> li = new ArrayList<>();

		try {

			getConnection();

			PreparedStatement pstmt = con.prepareStatement("select * from movie");

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				Movie movie = new Movie();

				movie.setName(rs.getString("name"));
				movie.setActor(rs.getString("actor"));
				movie.setActresses(rs.getString("actresses"));
				movie.setDirector(rs.getString("director"));
				movie.setReleasedate(rs.getDate("releasedate").toLocalDate());
				movie.setRating(rs.getDouble("rating"));
				movie.setDiscription(rs.getString("discription"));
				movie.setTicketprice(rs.getDouble("ticketprice"));

				li.add(movie);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return li;
	}
}