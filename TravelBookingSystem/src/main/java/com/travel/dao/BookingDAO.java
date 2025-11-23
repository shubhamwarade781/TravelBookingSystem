package com.travel.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.travel.model.Booking;
import com.travel.util.DBConnection;

public class BookingDAO {

    public int createBooking(Booking b) throws Exception {

        String insertBooking = "INSERT INTO bookings(trip_id, passenger_name, passenger_email, seats_booked) VALUES (?,?,?,?)";
        String updateSeats = "UPDATE trips SET available_seats = available_seats - ? WHERE id=?";

        Connection con = DBConnection.getConnection();
        con.setAutoCommit(false);

        try {

            // insert booking
            PreparedStatement ps1 = con.prepareStatement(insertBooking, Statement.RETURN_GENERATED_KEYS);
            ps1.setInt(1, b.getTripId());
            ps1.setString(2, b.getPassengerName());
            ps1.setString(3, b.getPassengerEmail());
            ps1.setInt(4, b.getSeatsBooked());
            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();
            rs.next();
            int id = rs.getInt(1);

            // update seats
            PreparedStatement ps2 = con.prepareStatement(updateSeats);
            ps2.setInt(1, b.getSeatsBooked());
            ps2.setInt(2, b.getTripId());
            ps2.executeUpdate();

            con.commit();
            return id;

        } catch (Exception e) {
            con.rollback();
            throw e;
        }
    }

    public Booking getBookingById(int id) {
        String sql = "SELECT * FROM bookings WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Booking b = new Booking();
                b.setId(rs.getInt("id"));
                b.setTripId(rs.getInt("trip_id"));
                b.setPassengerName(rs.getString("passenger_name"));
                b.setPassengerEmail(rs.getString("passenger_email"));
                b.setSeatsBooked(rs.getInt("seats_booked"));
                b.setBookingTime(rs.getTimestamp("booking_time"));
                return b;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    public List<Booking> getAllBookings() {

        List<Booking> list = new ArrayList<>();

        String sql = "SELECT * FROM bookings ORDER BY booking_time DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Booking b = new Booking();
                b.setId(rs.getInt("id"));
                b.setTripId(rs.getInt("trip_id"));
                b.setPassengerName(rs.getString("passenger_name"));
                b.setPassengerEmail(rs.getString("passenger_email"));
                b.setSeatsBooked(rs.getInt("seats_booked"));
                b.setBookingTime(rs.getTimestamp("booking_time"));
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
