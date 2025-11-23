package com.travel.servlet;

import com.travel.dao.BookingDAO;
import com.travel.model.Booking;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/BookTripServlet")
public class BookTripServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Booking b = new Booking();
            b.setTripId(Integer.parseInt(req.getParameter("tripId")));
            b.setPassengerName(req.getParameter("name"));
            b.setPassengerEmail(req.getParameter("email"));
            b.setSeatsBooked(Integer.parseInt(req.getParameter("seats")));

            // DAO call → returns bookingId
            int bookingId = new BookingDAO().createBooking(b);

            resp.sendRedirect("bookingSuccess.jsp?bookingId=" + bookingId);

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("bookTrip.jsp?error=1");
        }
    }
}
