import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class GetInputFromStudent {
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql:///JdbcPr";
        String userName="root";
        String password="@Ganu0031";
        Connection connection= DriverManager.getConnection(url,userName,password);
        Statement statement= connection.createStatement();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name :");
        String name=sc.next();
        System.out.println("Enter the age : ");
        int age=sc.nextInt();
        System.out.println("Enter the address: ");
        String address=sc.next();
        String insertQuery="Insert into student(`sname',`sage`,`saddress`)values('"+name+"',"+age+",'"+ address+"')";
        int affectedRow=statement.executeUpdate(insertQuery);
        System.out.println(affectedRow);
        statement.close();
        connection.close();
    }
}
