
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class addingJdbcToDataBase {

        public static void main(String[] args) throws ClassNotFoundException {
            String url = "jdbc:mysql://localhost:3306/students";
            String username = "root";
            String password = "8863073643";
            String query = "INSERT INTO CHILDRENS(id,name,roll) VALUE (101,'raunak',12)";
            String query2 = "SELECT *FROM CHILDRENS";
            String query3 = "CREATE DATABASE java";
            String query4 = "drop database java";

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                System.out.println("driver loded");
            } catch (Exception e) {
                System.out.println("Driver NOT loaded ");
                e.printStackTrace();
            }

            try {
                Connection con = DriverManager.getConnection(url, username, password);
                System.out.println("done");
                Statement st = con.createStatement();
                int row = st.executeUpdate(query4);
                ResultSet rs = st.executeQuery(query2);
                System.out.println(row);

                while(rs.next()) {
                    int id = rs.getInt("ID");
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
