import java.sql.Connection;
import java.util.List;
import java.util.Scanner;


public class switchFunctions {
	Scanner sc = new Scanner(System.in);
	private Student setStudent()
	{
		System.out.println("Enter Student Id");
		int id = sc.nextInt();
		System.out.println("Enter Student Name");
		String name = sc.next();
		System.out.println("Enter Student Branch");
		String branch = sc.next();
		System.out.println("Enter Student gender");
		String gender = sc.next();
		System.out.println("Enter Student email");
		String email = sc.next();
		System.out.println("Enter Student phone");
		String phone = sc.next();
		System.out.println("Enter Student address");
		String address = sc.next();
		Student s = new Student();
		s.setId(id);
		s.setName(name);
		s.setBranch(branch);
		s.setGender(gender);
		s.setEmail(email);
		s.setPhone(phone);
		s.setAddress(address);
		return s;
	}
	
	private void printStudent(Student s) {
		System.out.println("Id: "+s.getId());
		System.out.println("Name: "+s.getName());
		System.out.println("Branch: "+s.getBranch());
		System.out.println("Gender: "+s.getGender());
		System.out.println("Email: "+s.getEmail());
		System.out.println("Phone: "+s.getPhone());
		System.out.println("Address: "+s.getAddress());
		System.out.println("=====================================");
	}
	
	
	public void addStudent(Connection con) {
		Student s = setStudent();
		int result = JDBCConnection.addStudent(s,con);
		if(result>0) {
			System.out.println("Student Added Successfully");
		}
		else {
			System.out.println("Student Not Added");
		}
	}
	public void updateStudent(Connection con) {
		 Student s = setStudent();
		int result = JDBCConnection.updateStudent(s,con);
		if(result>0) {
			System.out.println("Student Updated Successfully");
		}
		else {
			System.out.println("Student Not Updated");
		}
	}
	public void deleteStudent(Connection con) {
		System.out.println("Enter Student Id");
		int id = sc.nextInt();
		int result = JDBCConnection.deleteStudent(id,con);
		if(result>0) {
			System.out.println("Student Deleted Successfully");
		}
		else {
			System.out.println("Student Not Deleted");
		}
	}
	public void displayStudent(Connection con) {
		List<Student> s =JDBCConnection.getAllStudents(con);
		for(Student st:s) {
			printStudent(st);
		}
	}
	
	public void displayById(Connection con) {
		System.out.println("Enter Student Id");
		int id = sc.nextInt();
		Student s= JDBCConnection.getStudentById(id,con);
		if(s!=null&& s.getId()==id) {
			printStudent(s);
		}
		else {
			System.out.println("Student Not Found");
		}
			
	}
}
