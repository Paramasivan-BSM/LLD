package utillities;

import java.sql.Connection;
import java.sql.DriverManager;

public class Jdbc {

    private static Connection con = null;

    private Jdbc() {}

    public static Connection getConnection() {

        try {
            // Load driver for JDK 25+
            Class.forName("com.mysql.cj.jdbc.Driver");

            if (con == null) {
                String url = "jdbc:mysql://localhost:3306/restaurant?useSSL=false&serverTimezone=UTC";
                String user = "root";
                String pass = "12345678";

                con = DriverManager.getConnection(url, user, pass);
                IO.println("DB Connected");
            }

        } catch (Exception e) {
            IO.println("Error Occured in DB Connection!");
            e.printStackTrace();
        }

        return con;
    }
}
