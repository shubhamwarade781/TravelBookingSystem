<%@ page import="com.travel.dao.TripDAO" %>
<%@ page import="com.travel.model.Trip" %>

<%
    int id = Integer.parseInt(request.getParameter("tripId"));
    Trip t = new TripDAO().getTripById(id);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Seats</title>
</head>
<body>

<h2>Update Available Seats</h2>

<form action="UpdateTripSeatsServlet" method="post">

    <input type="hidden" name="tripId" value="<%= t.getId() %>">

    Route: <b><%= t.getRoute() %></b><br><br>

    Available Seats: 
    <input type="number" name="availableSeats" value="<%= t.getAvailableSeats() %>" min="0"><br><br>

    <button type="submit">Update</button>

</form>

</body>
</html>
