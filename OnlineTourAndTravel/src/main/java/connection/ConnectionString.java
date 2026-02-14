package connection;
import java.sql.*;

import com.mysql.cj.jdbc.Driver;

import static connection.Provider.*;

public class ConnectionString {
	static Connection con=null;
	//single connection object for whole application since we used static
	static{
		try{
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			//we can use provider object properties because we statically imported Provider object
			con=DriverManager.getConnection(CONNECTION_URL,USERNAME,PASSWORD);
			}catch(Exception e){
				e.printStackTrace();
			}
	}
	//returns already existing connection object
	public static Connection getCon(){
		return con;
	}
}
