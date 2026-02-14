package userServlet;

import java.io.IOException;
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
//@WebServlet("/SelectPackage")
//public class SelectPackage extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		String packagename = request.getParameter("packagename");
//		HttpSession session =request.getSession();
//		
//		try{
//			Connection con=ConnectionString.getCon();//getting db connection
//			PreparedStatement ps = con.prepareStatement("select packagename from package where packagename= '"+packagename+"'");
//			ResultSet rs = ps.executeQuery();
//			if(rs.next()){
//			rs.getString(1);
//			session.setAttribute("packagename1", rs.getString(1));
//			}
//		
//	} catch (Exception e) {
//		e.printStackTrace();
//	}
//	}
//
//}

@WebServlet("/SelectPackage")
public class SelectPackage extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String packagename = request.getParameter("packagename");
        HttpSession session = request.getSession();

        try {
            Connection con = ConnectionString.getCon();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM package WHERE packagename = ?");
            ps.setString(1, packagename);
            ResultSet rs = ps.executeQuery();

            StringBuilder responseHTML = new StringBuilder();
            while (rs.next()) {
            	String imagePath = "../packages/" + rs.getString("image");
                responseHTML.append("<tr>")
                		.append("<td style='width:20%'><img src='../packages/").append(rs.getString("image")).append("' alt='Package Image' style='width:100%;'></td>")
                        .append("<td>").append(rs.getString("packagename")).append("</td>")
                        .append("<td>").append(rs.getString("place")).append("</td>")
                        .append("<td>").append(rs.getString("days")).append("</td>")
                        .append("<td>").append(rs.getString("cost")).append("</td>")
                        .append("<td><a href='../UpdatePackage?package=").append(rs.getString("packagename"))
                        .append("&place=").append(rs.getString("place"))
                        .append("&type=book'>Book</a></td>")
                        .append("</tr>");
            }
            response.setContentType("text/html");
            response.getWriter().write(responseHTML.toString());
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }
}


