package ProjectsClasses;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BDConnections {
//connect to the database and return the connection object
    public static java.sql.Connection connect() {

        try {
        	String url = "jdbc:postgresql://localhost:5432/Bill Generator";
            String id= "postgres";//USERNAME TA3K
            String password = "saraadem77";// PASSWOR TA3K NTI HNA 
//Java tries to connect to PostgreSQL using your INFO⬆️
            java.sql.Connection conn =DriverManager.getConnection(url,id, password);
                    
           System.out.println("Connected!");//JUST CONFIRMATION

            return conn;

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            return null;
        }
    }
}
