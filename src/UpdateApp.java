import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateApp {
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql:///JdbcPr";
        String username="root";
        String password="@Ganu0031";
        Connection connection=DriverManager.getConnection(url,username,password);
        Statement statement=connection.createStatement();
        String updateQuery="update student set sname='Sharada' where sid=1";
        int affectedRow=statement.executeUpdate(updateQuery);
        System.out.println(affectedRow);
        statement.close();
        connection.close();
    }
}
