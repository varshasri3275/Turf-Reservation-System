import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class User {

    public void register(String name, String email, String password) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.executeUpdate();
            System.out.println("User Registered Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public int login(String email, String password) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT user_id, role FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful!");
                System.out.println("Role: " + rs.getString("role"));
                return rs.getInt("user_id");
            } else {
                System.out.println("Invalid Credentials!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    public String getUserRole(int userId) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT role FROM users WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public void viewAllUsers() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM users";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("user_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("role")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}