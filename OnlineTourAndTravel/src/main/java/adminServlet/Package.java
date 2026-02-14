package adminServlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import connection.ConnectionString;
import java.sql.*;
/**
 * Servlet implementation class Package
 */
@WebServlet("/Package")
@MultipartConfig(
		  fileSizeThreshold = 1024 * 1024 * 1, // 1 MB
		  maxFileSize = 1024 * 1024 * 10,      // 10 MB
		  maxRequestSize = 1024 * 1024 * 100   // 100 MB
		)
public class Package extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String packagename = request.getParameter("packagename");
		String place = request.getParameter("place");
		String days = request.getParameter("days");
		String packageCost = request.getParameter("packageCost");
		PrintWriter out = response.getWriter();
		
		//RequestDispatcher rd = request.getRequestDispatcher("Admin/Package.jsp");		
		try {
			Connection con=ConnectionString.getCon();//getting db connection
			
			Part filePart=request.getPart("packageImage");
			String fileName=filePart.getSubmittedFileName();
			for (Part part : request.getParts())  {						
				part.write	("D:\\JavaProject\\OnlineTourAndTravel\\src\\main\\webapp\\packages\\" + fileName);
			}
			
			PreparedStatement ps = con.prepareStatement("select packagename from package where packagename ='"+packagename +"' and place='"+place+"'");
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				//request.setAttribute("message", "Package "+packagename +" with place "+place+" alredy Exist. Please enter another package");
				out.println("Package "+packagename +" with place "+place+" alredy Exist. Please enter another package");
			}
			else if(packagename.equals("")||place.equals("")||days.equals("")||packageCost.equals("")){
				//request.setAttribute("message","Invalid details");	
				out.println("Invalid details");	
			}else{
				PreparedStatement p = con.prepareStatement("insert into package(packagename,place,cost,days,image) value(?,?,?,?,?)");
				p.setString(1, packagename);
				p.setString(2, place);
				p.setString(3, packageCost);
				p.setString(4, days);
				p.setString(5, fileName);
				p.executeUpdate();
				//request.setAttribute("message","Package name "+packagename+" Added Successfully");
				out.println("Package name "+packagename+" Added Successfully");
			}
			//rd.forward(request, response);
					
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		/*
		
		try{
			Connection con=ConnectionString.getCon();//getting db connection
			PreparedStatement ps = con.prepareStatement("select packagename from package where packagename ='"+packagename +"' and place='"+place+"'");
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				out.println("Package "+packagename +" with place "+place+" alredy Exist. Please enter another package");
			}else if(packagename.equals("")||place.equals("")||days.equals("")||packageCost.equals("")){
				out.println("Invalid details");
			
			}else{
				PreparedStatement p = con.prepareStatement("insert into package(packagename,place,cost,days) value(?,?,?,?)");
				p.setString(1, packagename);
				p.setString(2, place);
				p.setString(3, packageCost);
				p.setString(4, days);
				p.executeUpdate();
				out.print("Package name "+packagename+" Added Successfully");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		*/
	}

}
