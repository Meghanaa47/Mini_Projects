package dao;
import java.sql.*;

import model.User;
public class UserDao {
	 private final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	 private final String USERNAME = "system";
	 private final String PASSWORD = "meghana47";
	 public Connection getConnect() throws Exception{
		 Class.forName("oracle.jdbc.driver.OracleDriver");
	     return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}
	 public User loginUser(String mail,String pass) throws Exception{
		 User user=null;
		 try(Connection con=getConnect()){
			 String sql="select *from loginuser where email=? and password=?";
			 PreparedStatement ps=con.prepareStatement(sql);
			 ps.setString(1, mail);
			 ps.setString(2, pass);
			 ResultSet rs=ps.executeQuery();
			 if(rs.next()) {
				    user=new User();
				    user.setName(rs.getString("name"));
				    user.setRegno(rs.getString("regno"));
	                user.setBranch(rs.getString("branch"));
	                user.setEmail(rs.getString("email"));
	                user.setPassword(rs.getString("password"));
			 }
		}
		 return user;
	 }
	 
	 public boolean isregistered(String email) throws Exception{
		 try(Connection con=getConnect()){
			 String sql="select email from loginuser where email=?";
			 PreparedStatement ps=con.prepareStatement(sql);
			 ps.setString(1,email);
			 ResultSet rs = ps.executeQuery();
		     return rs.next();
		 }
	 }
	 public boolean registerUser(User user) throws Exception{
		 boolean result=false;
		 
		 try(Connection con=getConnect()){
			 String sql="insert into loginuser values(?,?,?,?,?)";
			 PreparedStatement ps=con.prepareStatement(sql);
			    ps.setString(1, user.getName());
		        ps.setString(2, user.getRegno());
		        ps.setString(3, user.getBranch());
		        ps.setString(4, user.getEmail());
		        ps.setString(5, user.getPassword());
			int row= ps.executeUpdate();
			result =row>0; 
			 
		 }
		 return result;
	 }
    
}
