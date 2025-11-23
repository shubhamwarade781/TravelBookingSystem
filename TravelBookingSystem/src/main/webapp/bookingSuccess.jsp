<!DOCTYPE html>
<html>
<head>
    <title>Booking Success</title>
</head>
<body>

<h2>Booking Successful!</h2>

<%
    String bookingId = request.getParameter("bookingId");
%>

<p>Your Booking ID: <b><%= bookingId %></b></p>

<a href="GenerateTicketServlet?id=<%= bookingId %>">Download Ticket (PDF)</a><br><br>

<a href="viewBookings.jsp">View Bookings</a>

</body>
</html>
