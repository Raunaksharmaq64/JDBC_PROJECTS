
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/students";
        String username = "root";
        String password = "8863073643";
        String queery = "select * from childrens";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully ✅");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver NOT loaded ❌");
            e.printStackTrace();
        }

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("done");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(queery);

            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int roll = rs.getInt("roll");
                System.out.println("------------------------------------");
                System.out.println("id " + id);
                System.out.println("roll " + roll);
                System.out.println("name " + name);
            }

            st.close();
            con.close();
            st.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}
