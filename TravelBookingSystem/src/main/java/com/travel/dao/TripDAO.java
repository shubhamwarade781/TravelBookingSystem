package com.travel.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.travel.model.Trip;
import com.travel.util.DBConnection;

public class TripDAO {

    // Add Trip
    public boolean addTrip(Trip t) {

        String sql = "INSERT INTO trips(route, depart_date, depart_time, total_seats, available_seats, price) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getRoute());
            ps.setDate(2, t.getDepartDate());
            ps.setTime(3, t.getDepartTime());
            ps.setInt(4, t.getTotalSeats());
            ps.setInt(5, t.getAvailableSeats());
            ps.setDouble(6, t.getPrice());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // Get All Trips
    public List<Trip> getAllTrips() {

        List<Trip> list = new ArrayList<>();
        String sql = "SELECT * FROM trips ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Trip t = new Trip();
                t.setId(rs.getInt("id"));
                t.setRoute(rs.getString("route"));
                t.setDepartDate(rs.getDate("depart_date"));
                t.setDepartTime(rs.getTime("depart_time"));
                t.setTotalSeats(rs.getInt("total_seats"));
                t.setAvailableSeats(rs.getInt("available_seats"));
                t.setPrice(rs.getDouble("price"));

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // Get Trip By ID
    public Trip getTripById(int id) {

        String sql = "SELECT * FROM trips WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Trip t = new Trip();
                    t.setId(rs.getInt("id"));
                    t.setRoute(rs.getString("route"));
                    t.setDepartDate(rs.getDate("depart_date"));
                    t.setDepartTime(rs.getTime("depart_time"));
                    t.setTotalSeats(rs.getInt("total_seats"));
                    t.setAvailableSeats(rs.getInt("available_seats"));
                    t.setPrice(rs.getDouble("price"));
                    return t;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // Update seats
    public boolean updateTripSeats(int id, int seats) {

        String sql = "UPDATE trips SET available_seats=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, seats);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // Delete trip
    public boolean deleteTrip(int id) {

        String sql = "DELETE FROM trips WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
