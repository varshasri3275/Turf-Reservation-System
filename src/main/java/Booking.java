import java.sql.*;

public class Booking {

	public int bookTurf(int userId, int turfId, String date, String timeSlot) {

	    try (Connection con = DBConnection.getConnection()) {

	        // Check slot
	        String checkQuery = "SELECT * FROM booking WHERE turf_id=? AND booking_date=? AND time_slot=? AND status='CONFIRMED'";
	        PreparedStatement checkPs = con.prepareStatement(checkQuery);
	        checkPs.setInt(1, turfId);
	        checkPs.setDate(2, java.sql.Date.valueOf(date));
	        checkPs.setString(3, timeSlot);

	        ResultSet rs = checkPs.executeQuery();

	        if (rs.next()) {
	            System.out.println("❌ Slot already booked!");
	            return -1;
	        }

	        // Insert PENDING booking
	        String insertQuery = "INSERT INTO booking(user_id,turf_id,booking_date,time_slot,status) VALUES(?,?,?,?, 'PENDING')";
	        PreparedStatement ps = con.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS);

	        ps.setInt(1, userId);
	        ps.setInt(2, turfId);
	        ps.setDate(3, java.sql.Date.valueOf(date));
	        ps.setString(4, timeSlot);

	        ps.executeUpdate();

	        ResultSet generatedKeys = ps.getGeneratedKeys();
	        if (generatedKeys.next()) {
	            int bookingId = generatedKeys.getInt(1);
	            System.out.println("Booking Created. Proceed to Payment.");
	            return bookingId;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return -1;
	}
	public void cancelBooking(int bookingId, int userId) {
	    try (Connection con = DBConnection.getConnection()) {

	        String query = "DELETE FROM booking WHERE booking_id=? AND user_id=?";
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, bookingId);
	        ps.setInt(2, userId);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("✅ Booking Cancelled Successfully!");
	        } else {
	            System.out.println("❌ Booking not found!");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public void viewAllBookings() {
	    try (Connection con = DBConnection.getConnection()) {

	        String query = "SELECT * FROM booking";
	        Statement st = con.createStatement();
	        ResultSet rs = st.executeQuery(query);

	        while (rs.next()) {
	            System.out.println(
	                    rs.getInt("booking_id") + " | " +
	                    rs.getInt("user_id") + " | " +
	                    rs.getInt("turf_id") + " | " +
	                    rs.getDate("booking_date") + " | " +
	                    rs.getString("time_slot")
	            );
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}