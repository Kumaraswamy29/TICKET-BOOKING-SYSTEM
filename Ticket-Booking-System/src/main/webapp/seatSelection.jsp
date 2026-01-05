<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%
    String name = (String) request.getAttribute("name");
    String age = (String) request.getAttribute("age");
    String email = (String) request.getAttribute("email");
    String phone = (String) request.getAttribute("phone");
    List<String> bookedSeats = (List<String>) request.getAttribute("bookedSeats");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Select Seats</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; background: linear-gradient(to right,#6a11cb,#2575fc); display:flex; justify-content:center; align-items:center; min-height:100vh;}
        .container { background:white; padding:30px; border-radius:12px; text-align:center; box-shadow:0 8px 20px rgba(0,0,0,0.3); width:500px;}
        .seats { display:grid; grid-template-columns:repeat(5,50px); gap:15px; justify-content:center; margin-bottom:20px; }
        .seat { width:50px;height:50px;background:#ccc;border-radius:8px;cursor:pointer; display:flex; justify-content:center; align-items:center;font-weight:bold; transition:0.3s; }
        .seat.selected { background:#2575fc; color:white; }
        .seat.occupied { background:#ff4b5c; cursor:not-allowed; }
        button { padding:12px 25px; background:#2575fc; color:white; border:none; border-radius:8px; cursor:pointer; font-size:16px; transition:0.3s;}
        button:hover { background:#6a11cb; }
        p { margin:5px 0; font-weight:bold; }
    </style>
</head>
<body>
<div class="container">
    <h2>Select Your Seats</h2>
    <p id="selectedSeats">Selected Seats: None</p>
    <p id="totalPrice">Total Price: ₹0</p>
    <div class="seats" id="seats"></div>

    <form action="BookingServlet" method="post" id="seatForm">
        <input type="hidden" name="name" value="<%=name%>">
        <input type="hidden" name="age" value="<%=age%>">
        <input type="hidden" name="email" value="<%=email%>">
        <input type="hidden" name="phone" value="<%=phone%>">
        <input type="hidden" name="seatNumbers" id="seatNumbers">
        <input type="hidden" name="totalPrice" id="totalPriceInput">
        <button type="submit">Confirm Booking</button>
    </form>
</div>

<script>
const seatsContainer = document.getElementById('seats');
const selectedSeatsDisplay = document.getElementById('selectedSeats');
const totalPriceDisplay = document.getElementById('totalPrice');
const seatNumbersInput = document.getElementById('seatNumbers');
const totalPriceInput = document.getElementById('totalPriceInput');

const seatPrice = 200; 
const totalSeats = 20;


const bookedSeats = [<%= String.join(",", bookedSeats).replaceAll(",", "'") %>];

let selectedSeats = [];


for(let i=1;i<=totalSeats;i++){
    const seat = document.createElement('div');
    seat.classList.add('seat');
    seat.textContent = i;
    if(bookedSeats.includes(i.toString())) seat.classList.add('occupied');

    seat.addEventListener('click', () => {
        if(seat.classList.contains('occupied')) return;

        if(seat.classList.contains('selected')){
            seat.classList.remove('selected');
            selectedSeats = selectedSeats.filter(s => s != i);
        } else {
            seat.classList.add('selected');
            selectedSeats.push(i);
        }

        
        selectedSeatsDisplay.textContent = "Selected Seats: " + (selectedSeats.length ? selectedSeats.join(', ') : "None");
        const total = selectedSeats.length * seatPrice;
        totalPriceDisplay.textContent = "Total Price: ₹" + total;

       
        seatNumbersInput.value = selectedSeats.join(',');
        totalPriceInput.value = total;
    });

    seatsContainer.appendChild(seat);
}


document.getElementById('seatForm').addEventListener('submit', function(e){
    if(selectedSeats.length === 0){
        e.preventDefault();
        alert('Please select at least one seat!');
    }
});
</script>
</body>
</html>
