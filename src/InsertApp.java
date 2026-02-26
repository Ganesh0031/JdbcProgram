import javax.print.DocFlavor;
import java.sql.*;

public class InsertApp {
    public static void main(String[] args)throws SQLException {
        String url="jdbc:mysql:///JdbcPr";
        String userName="root";
        String password="@Ganu0031";
        Connection connection=DriverManager.getConnection(url,userName,password);
        Statement statement=connection.createStatement();
        int affectedRow=statement.executeUpdate("Insert into student (sname,sage,saddress) values ('Dipak','22','Akola')");
        System.out.println(affectedRow);
        statement.close();
        connection.close();

    }
}
