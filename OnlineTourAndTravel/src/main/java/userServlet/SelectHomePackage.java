package userServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import connection.ConnectionString;

/**
 * Servlet implementation class SelectePackage
 */
@WebServlet("/SelectHomePackage")
public class SelectHomePackage extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String packagename = request.getParameter("packagename");
        response.setContentType("text/html");

        try (PrintWriter out = response.getWriter()) {
            Connection con = ConnectionString.getCon();
            PreparedStatement ps;

            if ("all".equals(packagename)) {
                ps = con.prepareStatement("SELECT * FROM package");
            } else {
                ps = con.prepareStatement("SELECT * FROM package WHERE packagename = ?");
                ps.setString(1, packagename);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                out.println("<div class='col-sm-4'>");
                out.println("<div class='panel panel-default'>");
                out.println("<div class='panel-heading text-center'><strong>" + rs.getString("packagename") + "</strong></div>");
                out.println("<div class='panel-body'>");
                out.println("<img src='../packages/" + rs.getString("image") + "' alt='" + rs.getString("packagename") + "' class='img-responsive' style='height:200px; width:100%;'>");
                out.println("<p><strong>Place:</strong> " + rs.getString("place") + "</p>");
                out.println("<p><strong>Days:</strong> " + rs.getInt("days") + " days</p>");
                out.println("<p><strong>Cost:</strong> Rs. " + rs.getDouble("cost") + "</p>");
                out.println("<a class=\"btn btn-primary btn-block\" href=\"Login.jsp\">Book Now</a>");
                out.println("</div></div></div>");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

