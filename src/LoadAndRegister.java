import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class LoadAndRegister {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		Connection con = null;
		Statement stmt=null;
		ResultSet rst = null;
		int i=0;
		int j=0;
		String url ="jdbc:mysql://localhost:3306/Movie";
		String username = "root";
		String password = "Saisreeja@25";
	    String query1 = "create table cinema(mov_id int, mov_title varchar(20), mov_year integer, mov_lang varchar(20));";
		String query2 =  "insert into cinema values(1, 'kalki',2024,'telugu');"; 
		//String query =  "insert into cinema values(1, 'kalki',2024,'telugu');"; 
		//String query3="delete from cinema where mov_id=1";
		//String query4="drop table cinema";
		String query5="select * from cinema";
		
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Loaded and registered the Driver");
			con = DriverManager.getConnection(url,username,password);
			System.out.println("connection established successfully");
			stmt=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			//i=stmt.executeUpdate(query1);
			j=stmt.executeUpdate(query2);
			rst=stmt.executeQuery(query5);
			rst.afterLast();
			while(rst.previous())
			{
				System.out.println("mov_id:"+rst.getInt(1));
				System.out.println("mov_title:"+rst.getString(2));
				System.out.println("mov_year:"+rst.getInt(3));
				System.out.println("mov_lang:"+rst.getString(4));
				
			}
			
			
			System.out.println("records updated :"+(i+j));
		}
       catch(Exception e)
		{
    	   e.printStackTrace();
		}
		finally {
			con.close();
			stmt.close();
			rst.close();
			System.out.println("finally executed");
		}
	}

}
