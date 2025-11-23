<%@ page import="java.util.*, com.travel.model.Trip" %>

<%
    List<Trip> trips = (List<Trip>) request.getAttribute("trips");
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Trips</title>
</head>
<body>

<h2>Trips List</h2>

<% if (trips == null || trips.size() == 0) { %>
    <h3>No Trips Found</h3>
<% } else { %>

<table border="1" cellpadding="10">
<tr>
    <th>ID</th>
    <th>Route</th>
    <th>Date</th>
    <th>Time</th>
    <th>Available Seats</th>
    <th>Price</th>
    <th>Action</th>
</tr>

<% for (Trip t : trips) { %>
<tr>
    <td><%= t.getId() %></td>
    <td><%= t.getRoute() %></td>
    <td><%= t.getDepartDate() %></td>
    <td><%= t.getDepartTime() %></td>
    <td><%= t.getAvailableSeats() %></td>
    <td><%= t.getPrice() %></td>

    <td>
        <a href="bookTrip.jsp?tripId=<%= t.getId() %>">Book</a>
    </td>
</tr>
<% } %>

</table>

<% } %>

</body>
</html>
