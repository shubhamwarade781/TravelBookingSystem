<%@ page import="java.util.List" %>
<%@ page import="com.travel.dao.BookingDAO" %>
<%@ page import="com.travel.dao.TripDAO" %>
<%@ page import="com.travel.model.Booking" %>
<%@ page import="com.travel.model.Trip" %>

<!DOCTYPE html>
<html>
<head>
    <title>Bookings</title>
</head>
<body>

<h2>All Bookings</h2>

<%
    BookingDAO bdao = new BookingDAO();
    TripDAO tdao = new TripDAO();
    List<Booking> list = bdao.getAllBookings();
%>

<table border="1" cellpadding="10">
<tr>
    <th>ID</th>
    <th>Passenger</th>
    <th>Email</th>
    <th>Trip</th>
    <th>Seats</th>
    <th>Time</th>
    <th>Action</th>
</tr>

<% for (Booking b : list) {
       Trip t = tdao.getTripById(b.getTripId());
%>

<tr>
    <td><%= b.getId() %></td>
    <td><%= b.getPassengerName() %></td>
    <td><%= b.getPassengerEmail() %></td>
    <td><%= t.getRoute() %> ( <%= t.getDepartDate() %> )</td>
    <td><%= b.getSeatsBooked() %></td>
    <td><%= b.getBookingTime() %></td>

    <td>
        <a href="GenerateTicketServlet?id=<%= b.getId() %>">Ticket</a> |
        <a href="CancelBookingServlet?id=<%=b.getId()%>"
        onclick="return confirm('Cancel this booking?')">Cancel</a>
    </td>
</tr>

<% } %>

</table>

</body>
</html>
