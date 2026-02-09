package HMS;
import java.sql.Connection;
import java.sql.Statement; // Correct import
import java.sql.DriverManager;

public class con {
    Connection connection;
    Statement statement;

    public con() {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelMS", "root", "kakali@1993");
            statement = connection.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
