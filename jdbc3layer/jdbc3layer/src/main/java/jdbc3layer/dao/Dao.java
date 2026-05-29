package jdbc3layer.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jdbc3layer.entity.Restorant;

public class Dao {
	Connection con;
	
		{
			
			try
			{
				Class.forName("com.mysql.cj.jdbc.Driver"); 
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch82 ? user=root & password=sql123");
			}
			catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	

	public int insertData(Restorant r) throws SQLException {
		

             String sql = "INSERT INTO restorant VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setLong(1, r.getId());
            ps.setString(2, r.getName());
            ps.setString(3, r.getLoc());
            ps.setString(4, r.getFooditems());
            ps.setString(5, r.getRating());
            ps.setString(6, r.getDescription());

//            System.out.println(ps.executeUpdate());
            return ps.executeUpdate();

       
    }


	public ResultSet fetchAll() throws SQLException {
		PreparedStatement ps = con.prepareStatement("select * from restorant");
        ResultSet rs = ps.executeQuery();
		return rs;

		
	}


	public ResultSet fetchById(long id) throws SQLException {
	    PreparedStatement ps =con.prepareStatement("SELECT * FROM restorant WHERE id=?");
	    ps.setLong(1, id);
	    return ps.executeQuery();
	}


	public int updateRating(long id, String rating) throws SQLException {
	    PreparedStatement ps =
	            con.prepareStatement("UPDATE restorant SET rating=? WHERE id=?");

	    ps.setString(1, rating);
	    ps.setLong(2, id);

	    return ps.executeUpdate();
	}


	public int deleteData(long id) throws SQLException {
	    PreparedStatement ps =
	            con.prepareStatement("DELETE FROM restorant WHERE id=?");

	    ps.setLong(1, id);
	    return ps.executeUpdate();
	}




}
