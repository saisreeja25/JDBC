
public class All {
	import java.sql.*;
	import java.util.Scanner;

	    public static void main(String[] args) throws SQLException {
	        Connection con = null;
	        Statement stmt = null;
	        ResultSet rst = null;
	        Scanner sc = new Scanner(System.in);
	        String url = "jdbc:mysql://localhost:3306/Movie";
	        String username = "root";
	        String password = "Saisreeja@25";

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            con = DriverManager.getConnection(url, username, password);
	            stmt = con.createStatement();
	            System.out.println("Connected to DB successfully.");

	            boolean exit = false;
	            while (!exit) {
	                System.out.println("\nChoose an operation:");
	                System.out.println("1. Insert");
	                System.out.println("2. Delete");
	                System.out.println("3. Update");
	                System.out.println("4. Select");
	                System.out.println("5. Exit");
	                System.out.print("Enter choice: ");
	                int choice = sc.nextInt();
	                sc.nextLine(); // consume newline

	                switch (choice) {
	                    case 1: // Insert
	                        System.out.print("Enter Movie ID: ");
	                        int id = sc.nextInt();
	                        sc.nextLine(); // consume newline
	                        System.out.print("Enter Movie Title: ");
	                        String title = sc.nextLine();
	                        System.out.print("Enter Release Year: ");
	                        int year = sc.nextInt();
	                        sc.nextLine(); // consume newline
	                        System.out.print("Enter Language: ");
	                        String lang = sc.nextLine();

	                        String insertQuery = "INSERT INTO cinema VALUES(" + id + ", '" + title + "', " + year + ", '" + lang + "')";
	                        int insertCount = stmt.executeUpdate(insertQuery);
	                        System.out.println(insertCount + " record(s) inserted.");
	                        break;

	                    case 2: // Delete
	                        System.out.print("Enter Movie ID to delete: ");
	                        int delId = sc.nextInt();
	                        String deleteQuery = "DELETE FROM cinema WHERE mov_id=" + delId;
	                        int delCount = stmt.executeUpdate(deleteQuery);
	                        System.out.println(delCount + " record(s) deleted.");
	                        break;

	                    case 3: // Update
	                        System.out.print("Enter Movie ID to update: ");
	                        int updId = sc.nextInt();
	                        sc.nextLine(); // consume newline
	                        System.out.print("Enter new title: ");
	                        String newTitle = sc.nextLine();
	                        System.out.print("Enter new year: ");
	                        int newYear = sc.nextInt();
	                        sc.nextLine();
	                        System.out.print("Enter new language: ");
	                        String newLang = sc.nextLine();

	                        String updateQuery = "UPDATE cinema SET mov_title='" + newTitle + "', mov_year=" + newYear + ", mov_lang='" + newLang + "' WHERE mov_id=" + updId;
	                        int updCount = stmt.executeUpdate(updateQuery);
	                        System.out.println(updCount + " record(s) updated.");
	                        break;

	                    case 4: // Select
	                        String selectQuery = "SELECT * FROM cinema";
	                        rst = stmt.executeQuery(selectQuery);
	                        System.out.println("\n--- Movie Records ---");
	                        while (rst.next()) {
	                            System.out.println("ID: " + rst.getInt(1));
	                            System.out.println("Title: " + rst.getString(2));
	                            System.out.println("Year: " + rst.getInt(3));
	                            System.out.println("Language: " + rst.getString(4));
	                            System.out.println("-----------------------");
	                        }
	                        break;

	                    case 5: // Exit
	                        exit = true;
	                        System.out.println("Exiting the program...");
	                        break;

	                    default:
	                        System.out.println("Invalid choice. Try again.");
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            if (rst != null) rst.close();
	            if (stmt != null) stmt.close();
	            if (con != null) con.close();
	            sc.close();
	            System.out.println("Resources closed.");
	        }
	    }
	}



