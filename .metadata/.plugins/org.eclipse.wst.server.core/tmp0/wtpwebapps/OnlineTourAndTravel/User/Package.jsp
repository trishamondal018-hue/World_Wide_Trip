<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="java.sql.*" %>
<%@ page import="connection.ConnectionString"%>

<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
    <link rel="stylesheet" type="text/css" href="../home/Aside.css">
    <link rel="stylesheet" type="text/css" href="../home/Home.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.1.1/jquery.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
    <script type="text/javascript">
    $(document).ready(function(){
        // On changing the package name in the dropdown
        $('#packagename').change(function(){
            var packagename = $('#packagename').find('option:selected').val();  // Get selected package name
            if (packagename != 'select') {
                $.ajax({
                    type: 'POST',
                    data: { packagename: packagename },
                    url: '../SelectPackage',  // Your servlet URL
                    success: function(result) {
                        $('#packagetable tbody').html(result);  // Replace table content with the result
                    }
                });
            } else {
                location.reload();  // Reload page if 'select' is chosen
            }
        });
    });
    </script>

    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>Book Package</title>
</head>
<body>
<%@ include file="Header.jsp" %>
<%@ include file="Aside.jsp" %>

<section class="section" id="section1">
    <div class="sectiondev">
        <h3>Book Package</h3>
        <div style="max-height: 520px; overflow-y: auto; display:block;">
        <div class="col-sm-12">
            <div class="col-sm-4">
                <div class="form-group">
                    <div class="text-right">Select Package:</div>
                </div>
            </div>
            <div class="col-sm-3">
                <div class="form-group">
                    <%
                    try {
                        Connection con = ConnectionString.getCon();
                        PreparedStatement ps = con.prepareStatement("SELECT DISTINCT packagename FROM package");
                        ResultSet rs = ps.executeQuery();
                    %>
                    <select name="packagename" id="packagename" class="form-control">
                        <option value="select">Select Package</option>
                        <% while (rs.next()) { %>
                            <option value="<%= rs.getString(1) %>"><%= rs.getString(1) %></option>
                        <% } %>
                    </select>
                    <%
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    %>
                </div>
            </div>
        </div>

        <table class="table table-striped" id="packagetable">
            <thead>
                <tr>
                	<th>Image</th>
                    <th>Package Name</th>
                    <th>Place</th>
                    <th>No of Days</th>
                    <th>Cost</th>
                    <th>Book</th>
                </tr>
            </thead>
            <tbody id="packageCards">
                <%
                try {
                    Connection con = ConnectionString.getCon();
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM package");
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                %>
                <tr>
                	<td style="width:20%"><img src="../packages/<%= rs.getString("image") %>" width="100%"></td>
                    <td><%= rs.getString("packagename") %></td>
                    <td><%= rs.getString("place") %></td>
                    <td><%= rs.getString("days") %></td>
                    <td><%= rs.getString("cost") %></td>
                    <td><a href="../UpdatePackage?package=<%= rs.getString("packagename") %>&place=<%= rs.getString("place") %>&type=book">Book</a></td>
                </tr>
                <% 
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                %>
            </tbody>
        </table>
    </div>
    </div>
</section>

<%@ include file="../home/Footer.jsp" %>

</body>
</html>
