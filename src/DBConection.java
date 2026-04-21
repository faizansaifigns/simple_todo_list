import java.sql.Connection;
import java.sql.DriverManager;

public class DBConection {
    private static final String Url = "jdbc:mysql://localhost:3306/mydb";
    private static final String Username = "root";
    private static final String Password = "Exam@1234";
    public static Connection getConnection() {
        try{
            return DriverManager.getConnection(Url, Username, Password);
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
