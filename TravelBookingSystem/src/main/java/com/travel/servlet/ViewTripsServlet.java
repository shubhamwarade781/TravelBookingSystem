package com.travel.servlet;

import com.travel.dao.TripDAO;
import com.travel.model.Trip;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.RequestDispatcher;

import java.io.IOException;
import java.util.List;

@WebServlet("/ViewTripsServlet")
public class ViewTripsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        TripDAO dao = new TripDAO();
        List<Trip> trips = dao.getAllTrips();

        req.setAttribute("trips", trips);

        RequestDispatcher rd = req.getRequestDispatcher("viewTrips.jsp");
        rd.forward(req, resp);
    }
}
