package com.travel.servlet;

import com.travel.dao.BookingDAO;
import com.travel.dao.TripDAO;
import com.travel.model.Booking;
import com.travel.model.Trip;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

import java.io.IOException;

@WebServlet("/GenerateTicketServlet")
public class GenerateTicketServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String idParam = req.getParameter("id");

            if (idParam == null || idParam.isEmpty()) {
                resp.sendError(400, "Invalid booking ID");
                return;
            }

            int bookingId = Integer.parseInt(idParam);

            Booking b = new BookingDAO().getBookingById(bookingId);

            if (b == null) {
                resp.sendError(404, "Booking not found");
                return;
            }

            Trip t = new TripDAO().getTripById(b.getTripId());

            if (t == null) {
                resp.sendError(404, "Trip not found");
                return;
            }

            resp.setContentType("application/pdf");
            resp.setHeader("Content-Disposition", "attachment; filename=ticket_" + bookingId + ".pdf");

            try (PDDocument doc = new PDDocument()) {

                PDPage page = new PDPage(PDRectangle.A6);
                doc.addPage(page);

                try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {

                    cs.beginText();
                    cs.setFont(PDType1Font.HELVETICA_BOLD, 16);
                    cs.newLineAtOffset(30, 270);
                    cs.showText("Travel Booking Ticket");
                    cs.endText();

                    cs.beginText();
                    cs.setFont(PDType1Font.HELVETICA, 12);
                    cs.newLineAtOffset(30, 250);

                    cs.showText("Booking ID: " + b.getId());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Passenger: " + b.getPassengerName());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Email: " + b.getPassengerEmail());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Route: " + t.getRoute());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Date: " + t.getDepartDate());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Time: " + t.getDepartTime());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Seats Booked: " + b.getSeatsBooked());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Price per Seat: ₹" + t.getPrice());
                    cs.newLineAtOffset(0, -15);
                    cs.showText("Total Amount: ₹" + (t.getPrice() * b.getSeatsBooked()));

                    cs.endText();
                }

                doc.save(resp.getOutputStream());
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, "Error generating PDF");
        }
    }
}
