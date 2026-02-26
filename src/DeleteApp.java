import java.sql.*;

public class DeleteApp {
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql:///JdbcPr";
        String userName="root";
        String password="@Ganu0031";
        Connection connection=DriverManager.getConnection(url,userName,password);
        Statement statement= connection.createStatement();
        String deleteQuery="Delete from student where sid=1";
        int affectedRow=statement.executeUpdate(deleteQuery);
        System.out.println(affectedRow);
        statement.close();
        connection.close();
    }
}
