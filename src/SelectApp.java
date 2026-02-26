import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class SelectApp {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Driver is loaded");
            String url = "jdbc:mysql:///JdbcPr";
            String username="root";
            String password="@Ganu0031";
            Connection connection= DriverManager.getConnection(url,username,password);
            Statement statement=connection.createStatement();
            String sqlSelectQuery="select sid,sname,sage,saddress from Student";
            ResultSet resultSet=statement.executeQuery(sqlSelectQuery);
            System.out.println("SID\tSNAME\tSAGE\tSADDRESS");
            while(resultSet.next()){
                int sid=resultSet.getInt(1);
                String sname=resultSet.getString(2);
                int sage=resultSet.getInt(3);
                String saddress=resultSet.getString(4);
                System.out.println(sid+"\t"+sname+"\t"+sage+"\t"+saddress);
            }
            resultSet.close();
            statement.close();
            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
