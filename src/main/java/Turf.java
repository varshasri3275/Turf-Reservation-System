import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Turf {

    public void viewTurfs() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM turf";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("turf_id") + " | " +
                        rs.getString("turf_name") + " | " +
                        rs.getString("location") + " | " +
                        rs.getDouble("price_per_hour"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void addTurf(String name, String location, double price) {
        try (Connection con = DBConnection.getConnection()) {

            String query = "INSERT INTO turf(turf_name,location,price_per_hour) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, location);
            ps.setDouble(3, price);

            ps.executeUpdate();
            System.out.println("✅ Turf Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public double getTurfPrice(int turfId) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT price_per_hour FROM turf WHERE turf_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, turfId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("price_per_hour");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}