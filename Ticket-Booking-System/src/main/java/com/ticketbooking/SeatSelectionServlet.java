package com.ticketbooking;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatSelectionServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("name", request.getParameter("name"));
        request.setAttribute("age", request.getParameter("age"));
        request.setAttribute("email", request.getParameter("email"));
        request.setAttribute("phone", request.getParameter("phone"));

        List<String> bookedSeats = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ticket_system","root","yourpassword");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT seat_number FROM bookings");
            while(rs.next()){
                bookedSeats.add(rs.getString("seat_number"));
            }
            con.close();
        } catch(Exception e){ e.printStackTrace(); }

        request.setAttribute("bookedSeats", bookedSeats);
        RequestDispatcher rd = request.getRequestDispatcher("seatSelection.jsp");
        rd.forward(request, response);
    }
}
