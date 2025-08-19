package dao;
import java.sql.*;
import java.util.*;

import model.User;
public class UserDAO {
	private String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private String DB_USER = "system";
    private String DB_PASS = "meghana47";
    private static final String insertUser="insert into Userss(name,email,country) values(?,?,?)";
    private static final String selectUser="select id,name,email,country from Userss where id=?";
    private static final String selectAll="select *from Userss";
    private static final String deleteUser="delete from Userss where id=?";
    private static final String updateUser="update userss set name=?,email=?,country=? where id=?";
    public UserDAO() {}
    protected Connection getConnect() {
    	Connection con=null;
    	try {
    		Class.forName("oracle.jdbc.driver.OracleDriver");
    		con=DriverManager.getConnection(DB_URL,DB_USER,DB_PASS);
    	}catch(SQLException | ClassNotFoundException e) {
    		e.printStackTrace();
    	}
    	return con;
    }
    public void InsertUser(User user) throws SQLException{
    	try(Connection con=getConnect(); PreparedStatement ps=con.prepareStatement(insertUser)){
    		ps.setString(1, user.getName());
    		ps.setString(2, user.getEmail());
            ps.setString(3, user.getCountry());
            ps.executeUpdate();
    	}
    }
    public User SelectUser(int id) {
    	User user=null;
    	try(Connection con=getConnect(); PreparedStatement ps=con.prepareStatement(selectUser)){
    		ps.setInt(1, id);
    		ResultSet rs=ps.executeQuery();
    		if(rs.next()) {
    			String name=rs.getString("name");
    			 String email = rs.getString("email");
                 String country = rs.getString("country");
                 user = new User(id, name, email, country);
    		}
    	}catch(SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
   public List<User> SelectAll(){
	   List<User> users=new ArrayList<>();
	   try(Connection con=getConnect(); PreparedStatement ps=con.prepareStatement(selectAll)){
		  ResultSet rs= ps.executeQuery();
		  while (rs.next()) {
              int id = rs.getInt("id");
              String name = rs.getString("name");
              String email = rs.getString("email");
              String country = rs.getString("country");
              users.add(new User(id, name, email, country));
          }}catch(SQLException e) {
              e.printStackTrace();
          }
          return users;
   }
   public boolean DeleteUser(int id) throws SQLException{
	   boolean deleted;
	   try(Connection connection = getConnect();
	             PreparedStatement ps = connection.prepareStatement(deleteUser)){
		   ps.setInt(1, id);
		   deleted=ps.executeUpdate()>0;
	   }
	   return deleted;
   }
   public boolean UpdateUser(User user) throws SQLException{
	   boolean updated;
	   try(Connection connection = getConnect();
	             PreparedStatement ps = connection.prepareStatement(updateUser)) {
		   ps.setString(1, user.getName());
           ps.setString(2, user.getEmail());
           ps.setString(3, user.getCountry());
           ps.setInt(4, user.getId());
           updated = ps.executeUpdate()>0;
      }
	   return updated;
   }
}
    

