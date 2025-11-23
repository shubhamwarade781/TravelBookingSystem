<!DOCTYPE html>
<html>
<head>
    <title>Add Trip</title>
</head>
<body>

<h2>Add New Trip</h2>

<form action="AddTripServlet" method="post">

    Route: <input type="text" name="route" required><br><br>

    Departure Date: <input type="date" name="departDate" required><br><br>

    Departure Time: <input type="time" name="departTime" required><br><br>

    Total Seats: <input type="number" name="totalSeats" required min="1"><br><br>

    Price per seat: <input type="number" step="0.01" name="price" required><br><br>

    <button type="submit">Add Trip</button>

</form>

</body>
</html>
