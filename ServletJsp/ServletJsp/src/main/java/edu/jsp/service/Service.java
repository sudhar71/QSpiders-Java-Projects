package edu.jsp.service;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import edu.jsp.entity.Movie;
import edu.jsp.repository.Repository;

@WebServlet("/display")
public class Service extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Repository repository = new Repository();
		List<Movie> li = repository.fetchAll();
		req.setAttribute("List", li);
		RequestDispatcher rd = req.getRequestDispatcher("Display.jsp");
		rd.forward(req, resp);

	}
}
