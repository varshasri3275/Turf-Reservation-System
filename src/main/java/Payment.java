import java.sql.*;
import java.util.Random;

public class Payment {

    public boolean processPayment(int bookingId, double amount, String method) {

        try (Connection con = DBConnection.getConnection()) {

            // Simulate payment success (90% success rate)
            Random random = new Random();
            boolean success = random.nextInt(100) < 90;

            String status = success ? "SUCCESS" : "FAILED";

            String query = "INSERT INTO payment(booking_id, amount, payment_method, payment_status) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookingId);
            ps.setDouble(2, amount);
            ps.setString(3, method);
            ps.setString(4, status);

            ps.executeUpdate();

            if (success) {
                // Update booking status
                String update = "UPDATE booking SET status='CONFIRMED' WHERE booking_id=?";
                PreparedStatement ups = con.prepareStatement(update);
                ups.setInt(1, bookingId);
                ups.executeUpdate();

                System.out.println("✅ Payment Successful!");
                return true;
            } else {
                System.out.println("❌ Payment Failed!");
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}