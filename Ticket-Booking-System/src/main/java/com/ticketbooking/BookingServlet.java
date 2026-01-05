package com.ticketbooking;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.UUID;

public class BookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String seatNumbers = request.getParameter("seatNumbers"); 
        String totalPrice = request.getParameter("totalPrice");   

        String ticketId = "TICKET-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ticket_system","root","Swamy@29");

            if(seatNumbers != null && !seatNumbers.isEmpty()){
                String[] seats = seatNumbers.split(",");
                int totalSeats = seats.length;
                int pricePerSeat = Integer.parseInt(totalPrice) / totalSeats;

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO bookings(name, age, email, phone, seat_number, price, ticket_id) VALUES(?,?,?,?,?,?,?)");

                for(String seat : seats){
                    ps.setString(1, name);
                    ps.setInt(2, Integer.parseInt(age));
                    ps.setString(3, email);
                    ps.setString(4, phone);
                    ps.setString(5, seat);
                    ps.setInt(6, pricePerSeat);
                    ps.setString(7, ticketId);
                    ps.executeUpdate();
                }
            }

            con.close();
        } catch(Exception e){ e.printStackTrace(); }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Ticket Confirmed</title>");

        out.println("<style>");
        out.println("body{font-family:Poppins,Segoe UI;background:linear-gradient(135deg,#0f172a,#1e3a8a);padding-top:35px;color:white;text-align:center;}");
        out.println(".ticket{width:480px;margin:auto;background:#020617;border-radius:25px;box-shadow:0 0 40px rgba(0,0,0,.8);overflow:hidden;border:2px solid #3b82f6;}");
        out.println(".top{padding:25px;background:linear-gradient(135deg,#06b6d4,#3b82f6,#8b5cf6);}");
        out.println(".top h2{margin:0;color:black;}");
        out.println(".check{font-size:45px;color:#0f172a;}");
        out.println(".cut{height:22px;background:repeating-linear-gradient(90deg,#0f172a 0 8px,#020617 8px 16px);}");
        out.println(".content{padding:20px;text-align:left;}");
        out.println(".row{display:flex;justify-content:space-between;margin:8px 0;font-size:15px;}");
        out.println(".label{color:#9ca3af;}");
        out.println(".value{font-weight:bold;color:white;}");
        out.println(".footer{text-align:center;padding:12px;font-size:12px;color:#9ca3af;}");
        out.println("button{margin-top:14px;padding:12px 20px;border-radius:12px;border:none;background:#22d3ee;color:black;font-weight:bold;cursor:pointer;}");
        out.println("button:hover{transform:scale(1.05);}");
        out.println("@media print{button{display:none;}.ticket{box-shadow:none;border:none;margin-top:0;}}");
        out.println("</style></head>");

        out.println("<body>");

        out.println("<div class='ticket'>");

        out.println("<div class='top'>");
        out.println("<div class='check'>✔</div>");
        out.println("<h2>BOOKING CONFIRMED</h2>");
        out.println("<p style='color:#111827;'>Thank you for booking your ticket</p>");
        out.println("</div>");

        out.println("<div class='cut'></div>");

        out.println("<div class='content'>");

        out.println("<div class='row'><div class='label'>Ticket ID</div><div class='value'>" + ticketId + "</div></div>");
        out.println("<div class='row'><div class='label'>Name</div><div class='value'>" + name + "</div></div>");
        out.println("<div class='row'><div class='label'>Age</div><div class='value'>" + age + "</div></div>");
        out.println("<div class='row'><div class='label'>Email</div><div class='value'>" + email + "</div></div>");
        out.println("<div class='row'><div class='label'>Phone</div><div class='value'>" + phone + "</div></div>");
        out.println("<div class='row'><div class='label'>Seats</div><div class='value'>" + seatNumbers + "</div></div>");
        out.println("<div class='row'><div class='label'>Total Price</div><div class='value'>₹" + totalPrice + "</div></div>");

        out.println("</div>");

        out.println("<div class='cut'></div>");

        out.println("<div class='footer'> • Non-refundable • Show this ticket at entry</div>");

        out.println("</div>");

        out.println("<button onclick='window.print()'>🖨 Print Ticket</button>");

        out.println("</body></html>");




    }
}
