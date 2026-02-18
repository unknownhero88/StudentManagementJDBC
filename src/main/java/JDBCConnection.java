import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JDBCConnection {

	public static void main(String...gg) {
		Connection con = getConnection();
		if(con!=null) {
			System.out.println("Connection Established");
		}
		else {
			System.out.println("Connection Not Established");
		}
	}
	public static Connection getConnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3307/javabase", "root", "7896");
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return con;
	}
	
	public static void closeConnection(Connection con) {
		try {
			if(con!=null) {
				con.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static int addStudent(Student s, Connection con) {
		int result=0;
		String qr= "insert into student (id,name,branch,gender,email,phone,address) values(?,?,?,?,?,?,?)";
		
		try (
			
			PreparedStatement ps = con.prepareStatement(qr)){
			ps.setInt(1, s.getId());
			ps.setString(2, s.getName());
			ps.setString(3, s.getBranch());
			ps.setString(4, s.getGender());
			ps.setString(5, s.getEmail());
			ps.setString(6, s.getPhone());
			ps.setString(7, s.getAddress());
			result=ps.executeUpdate();
			ps.close();
			} catch (Exception e) {
				e.printStackTrace();
				}
		return result;
		}
	
	public static int updateStudent(Student s, Connection con) {
		int result=0;
		String qr= "update student set name=?,branch=?,gender=?,email=?,phone=?,address=? where id=?";
		try (
			
			PreparedStatement ps = con.prepareStatement(qr)){
			ps.setString(1, s.getName());
			ps.setString(2, s.getBranch());
			ps.setString(3, s.getGender());
			ps.setString(4, s.getEmail());
			ps.setString(5, s.getPhone());
			ps.setString(6, s.getAddress());
			ps.setInt(7, s.getId());
			result=ps.executeUpdate();
			ps.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public static int deleteStudent(int id, Connection con) {
		int result=0;
		String qr= "delete from student where id=?";
		try (
			PreparedStatement ps = con.prepareStatement(qr)){
			ps.setInt(1, id);
			result=ps.executeUpdate();
			ps.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public static List<Student> getAllStudents(Connection con) {
		List<Student> li = new ArrayList<>();
		String qr= "select * from student";
		try (
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(qr);){
			while(rs.next()) {
				Student s = new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setBranch(rs.getString("branch"));
				s.setGender(rs.getString("gender"));
				s.setEmail(rs.getString("email"));
				s.setPhone(rs.getString("phone"));
				s.setAddress(rs.getString("address"));
				li.add(s);
			}
			st.close();
			rs.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
		return li;
	}
	
	public static Student getStudentById(int id, Connection con)
	{
		Student s = null;
		String qr= "select * from student where id=?";
		try (
			PreparedStatement ps = con.prepareStatement(qr)){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				s = new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setBranch(rs.getString("branch"));
				s.setGender(rs.getString("gender"));
				s.setEmail(rs.getString("email"));
				s.setPhone(rs.getString("phone"));
				s.setAddress(rs.getString("address"));
			}
			ps.close();
			rs.close();
			}catch (Exception e) {
				e.printStackTrace();
			}
		return s;
	}
		
}
