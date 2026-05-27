package bankDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBunit {
	
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private static final String URL = "jdbc:mysql://localhost:3306/bank_application_system";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "password";

    public static Connection makeConnection() {

        Connection con = null;

        try {

            Class.forName(DRIVER);

            con = DriverManager.getConnection(URL,USERNAME,PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return con;
    }

}
