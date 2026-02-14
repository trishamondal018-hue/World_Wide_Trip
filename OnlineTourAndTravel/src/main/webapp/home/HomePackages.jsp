<%@page import="connection.ConnectionString"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">

<link rel="stylesheet" type="text/css" href="home/Login.css">
<link rel="stylesheet" type="text/css" href="home/Home.css">

<!-- jQuery library -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.1.1/jquery.min.js"></script>

<!-- Latest compiled JavaScript -->
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>

<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="viewport" content="width=device-width, initial-scale=1">

<style>
.panel {
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    border-radius: 5px;
}

.panel img {
    border-radius: 5px 5px 0 0;
}

.panel-body {
    font-size: 14px;
    line-height: 1.5;
}

.btn-primary {
    background-color: #007bff;
    border-color: #007bff;
}

.btn-primary:hover {
    background-color: #0056b3;
    border-color: #004085;
}

</style>

<title>Home Packages</title>
</head>
<body>
<script type="text/javascript">
$(document).ready(function () {
    // Fetch all packages on page load
    $.ajax({
        type: 'POST',
        url: '../SelectHomePackage',
        data: { packagename: 'all' },
        success: function (result) {
            $('#packageCards').html(result);
        },
        error: function (xhr, status, error) {
            console.error("Error fetching packages: " + error);
        }
    });

    // Handle filtering on package selection
    $('#packagename').change(function () {
        var packagename = $(this).val();
        $.ajax({
            type: 'POST',
            url: '../SelectHomePackage',
            data: { packagename: packagename },
            success: function (result) {
                $('#packageCards').html(result);
            },
            error: function (xhr, status, error) {
                console.error("Error fetching filtered packages: " + error);
            }
        });
    });
});


</script>
<%@ include file ="Header.jsp" %>

<section class="section">
	<div class="sectiondev">
	
		<div class="col-sm-12">
			<div class="col-sm-4">
				<div class="form-group">
					<div class="text-right">
		    		Select Package:
		    		</div>
		    	</div>
		    </div>
		    <div class="col-sm-3">
		    	<div class="form-group">
		    		<%
		    		try {
		    			Connection con = ConnectionString.getCon();
		    			PreparedStatement ps = con.prepareStatement("select DISTINCT packagename from package");
		    			ResultSet rs = ps.executeQuery();
		    		%>
		    			<select name="packagename" id="packagename" class="form-control">
		    			<option value="select">select</option>
		    			<%while(rs.next()){ %>
		    				<option value="<%=rs.getString(1)%>" ><%=rs.getString(1) %></option>
		    			<%} %>
		    			</select>
		    			<% 
		    			}
		    		catch (Exception e) {
		    			e.printStackTrace();
		    			}%>
		    	</div>
			</div>
		</div>
	</div>
</section>

<div class="container">
    <div class="row" id="packageCards">
        <% 
            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/tourism", "root", "TM15@bandana");
                PreparedStatement ps = con.prepareStatement("SELECT * FROM package");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
        %>
        <div class="col-sm-4">
            <div class="panel panel-default">
                <div class="panel-heading text-center"><strong><%= rs.getString("packagename") %></strong></div>
                <div class="panel-body">
                    <img src="../packages/<%= rs.getString("image") %>" alt="<%= rs.getString("packagename") %>" class="img-responsive" style="height:200px; width:100%;">
                    <p><strong>Place:</strong> <%= rs.getString("place") %></p>
                    <p><strong>Days:</strong> <%= rs.getInt("days") %> days</p>
                    <p><strong>Cost:</strong> Rs. <%= rs.getDouble("cost") %></p>
                    <a class="btn btn-primary btn-block" href="Login.jsp">Book Now</a>
                </div>
            </div>
        </div>
        <% 
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        %>
    </div>
</div>


<%@ include file="Footer.jsp" %>
</body>
</html>