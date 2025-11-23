package com.travel.servlet;

import com.travel.dao.TripDAO;
import com.travel.model.Trip;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

@WebServlet("/AddTripServlet")
public class AddTripServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Trip t = new Trip();

            t.setRoute(req.getParameter("route"));

            String d = req.getParameter("departDate");
            String tm = req.getParameter("departTime");

            t.setDepartDate(Date.valueOf(d));
            t.setDepartTime(Time.valueOf(tm + ":00"));

            int seats = Integer.parseInt(req.getParameter("totalSeats"));
            t.setTotalSeats(seats);
            t.setAvailableSeats(seats);

            t.setPrice(Double.parseDouble(req.getParameter("price")));

            boolean ok = new TripDAO().addTrip(t);

            if (ok) {
                // ✔ Correct redirect
                resp.sendRedirect("ViewTripsServlet");
            } else {
                resp.sendRedirect("addTrip.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("addTrip.jsp?error=1");
        }
    }
}
