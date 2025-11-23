package com.travel.servlet;

import com.travel.dao.BookingDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/CancelBookingServlet")
public class CancelBookingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String idParam = req.getParameter("id");

            if (idParam == null || idParam.isEmpty()) {
                resp.sendRedirect("viewBookings.jsp?error=Invalid Booking ID");
                return;
            }

            int bookingId = Integer.parseInt(idParam);

            boolean status = new BookingDAO().cancelBooking(bookingId);

            if (status) {
                resp.sendRedirect("viewBookings.jsp?msg=Booking Cancelled");
            } else {
                resp.sendRedirect("viewBookings.jsp?error=Unable to Cancel Booking");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("viewBookings.jsp?error=Something went wrong");
        }
    }
}
