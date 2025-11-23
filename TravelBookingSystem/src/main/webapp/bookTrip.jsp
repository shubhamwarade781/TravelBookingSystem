<%@ page import="com.travel.dao.TripDAO" %>
<%@ page import="com.travel.model.Trip" %>

<%
    int tripId = Integer.parseInt(request.getParameter("tripId"));
    Trip trip = new TripDAO().getTripById(tripId);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Book Trip</title>
</head>
<body>

<h2>Book Trip</h2>

<p>
    <b>Route:</b> <%= trip.getRoute() %><br>
    <b>Date:</b> <%= trip.getDepartDate() %><br>
    <b>Time:</b> <%= trip.getDepartTime() %><br>
    <b>Available Seats:</b> <%= trip.getAvailableSeats() %><br>
</p>

<form action="BookTripServlet" method="post">

    <input type="hidden" name="tripId" value="<%= trip.getId() %>">

    Name: <input type="text" name="name" required><br><br>

    Email: <input type="email" name="email" required><br><br>

    Seats: <input type="number" name="seats" required min="1" max="<%=trip.getAvailableSeats()%>"><br><br>

    <button type="submit">Confirm Booking</button>

</form>

</body>
</html>
