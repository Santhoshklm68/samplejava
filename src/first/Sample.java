package first;
import java.sql.*;

public class Sample {

    public static void main(String[] args) {
        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/school", "root", "root");

            String sql = "SELECT * FROM student";

            // Create Statement
            Statement st = con.createStatement();

            // Execute Query
            ResultSet rs = st.executeQuery(sql);

            System.out.printf("%-3s %-20s %-20s\n", "ID","Name","Email");

            while (rs.next()) {
                System.out.printf(
                        "%-3s %-20s %-20s\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                );
            }

            // Close resources
            rs.close();
            st.close();
            con.close();

            System.out.println("_____Values displayed successfully_____");

        } catch (Exception e) {
            System.out.println("Database not available");
            e.printStackTrace();
        }
    }
}
