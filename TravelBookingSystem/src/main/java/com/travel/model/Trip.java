package com.travel.model;

import java.sql.Date;
import java.sql.Time;

public class Trip {

    private int id;
    private String route;
    private Date departDate;
    private Time departTime;
    private int totalSeats;
    private int availableSeats;
    private double price;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }
    public Date getDepartDate() { return departDate; }
    public void setDepartDate(Date departDate) { this.departDate = departDate; }
    public Time getDepartTime() { return departTime; }
    public void setDepartTime(Time departTime) { this.departTime = departTime; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
