import com.mysql.cj.jdbc.Driver;

import javax.sql.ConnectionEventListener;
import java.sql.*;

public class Main {
     public static void main(String[] args) throws SQLException {

        String username="root";
        String password="@Ganu0031";
        String db="jdbc:mysql:///collage";
        Connection connection= DriverManager.getConnection(db,username,password);
        System.out.println("Connection Establish");
        Statement st= connection.createStatement();
        //System.out.println("Error occured here");
        String sql="SELECT * FROM student ;";
        ResultSet rs=st.executeQuery(sql);
        while (rs.next()){
            System.out.print(rs.getInt(1)+" ");
            System.out.print(rs.getString(2)+" ");
            System.out.print(rs.getString(3)+" ");
            System.out.print(rs.getInt(4)+" ");
            System.out.println();
        }
    }
}