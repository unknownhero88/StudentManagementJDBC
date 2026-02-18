import java.sql.Connection;

public class Demo extends messageString {

	public static void main(String...gg) {
		
		
		int ch=0;
		Connection con = JDBCConnection.getConnection();
		
		try {
		switchFunctions sf = new switchFunctions();
		System.out.println(StartMsg);
		while(ch!=6) {
			if(ch!=0) {System.out.println(menuMsg);}
		ch=new java.util.Scanner(System.in).nextInt();		
		switch(ch) {
		case 1:
			System.out.println(addMsg);
			sf.addStudent(con);
			break;
		case 2:
			System.out.println(updateMsg);
			sf.updateStudent(con);
			break;
		case 3:
			System.out.println(deleteMsg);
			sf.deleteStudent(con);
			break;
		case 4:
			System.out.println(displayMsg);
			sf.displayStudent(con);
			break;
		case 5:
			System.out.println(displayByIdMsg);
			sf.displayById(con);
			break;
		case 6:
			System.out.println(exitMsg);
			break;
		default:
			System.out.println(invalidMsg);
			}
		}
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			JDBCConnection.closeConnection(con);
		}
	}
}
