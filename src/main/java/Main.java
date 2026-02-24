import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        User user = new User();
        Turf turf = new Turf();
        Booking booking = new Booking();
        Payment payment = new Payment();

        while (true) {

            System.out.println("\n===== TURF RESERVATION SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ---------------- REGISTER ----------------
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String pass = sc.nextLine();
                    user.register(name, email, pass);
                    break;

                // ---------------- LOGIN ----------------
                case 2:
                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String loginPass = sc.nextLine();

                    int userId = user.login(loginEmail, loginPass);

                    if (userId != -1) {

                        String role = user.getUserRole(userId);

                        // ================= USER MENU =================
                        if (role.equalsIgnoreCase("USER")) {

                            while (true) {
                                System.out.println("\n--- USER MENU ---");
                                System.out.println("1. View Turfs");
                                System.out.println("2. Book Turf");
                                System.out.println("3. Cancel Booking");
                                System.out.println("4. Logout");
                                System.out.print("Enter choice: ");

                                int userChoice = sc.nextInt();
                                sc.nextLine();

                                if (userChoice == 1) {
                                    turf.viewTurfs();
                                }

                                else if (userChoice == 2) {

                                    System.out.print("Enter Turf ID: ");
                                    int turfId = sc.nextInt();
                                    sc.nextLine();

                                    System.out.print("Enter Date (yyyy-mm-dd): ");
                                    String date = sc.nextLine();

                                    System.out.print("Enter Time Slot: ");
                                    String slot = sc.nextLine();

                                    int bookingId = booking.bookTurf(userId, turfId, date, slot);

                                    if (bookingId != -1) {

                                        System.out.print("Enter Payment Method (UPI/Card/Cash): ");
                                        String method = sc.nextLine();

                                        double amount = turf.getTurfPrice(turfId);

                                        payment.processPayment(bookingId, amount, method);
                                    }
                                }

                                else if (userChoice == 3) {

                                    System.out.print("Enter Booking ID to cancel: ");
                                    int bookingId = sc.nextInt();
                                    sc.nextLine();

                                    booking.cancelBooking(bookingId, userId);
                                }

                                else if (userChoice == 4) {
                                    break;
                                }
                            }
                        }

                        // ================= ADMIN MENU =================
                        else if (role.equalsIgnoreCase("ADMIN")) {

                            while (true) {
                                System.out.println("\n--- ADMIN DASHBOARD ---");
                                System.out.println("1. Add Turf");
                                System.out.println("2. View All Bookings");
                                System.out.println("3. View All Users");
                                System.out.println("4. Logout");
                                System.out.print("Enter choice: ");

                                int adminChoice = sc.nextInt();
                                sc.nextLine();

                                if (adminChoice == 1) {

                                    System.out.print("Enter Turf Name: ");
                                    String turfName = sc.nextLine();

                                    System.out.print("Enter Location: ");
                                    String location = sc.nextLine();

                                    System.out.print("Enter Price per Hour: ");
                                    double price = sc.nextDouble();
                                    sc.nextLine();

                                    turf.addTurf(turfName, location, price);
                                }

                                else if (adminChoice == 2) {
                                    booking.viewAllBookings();
                                }

                                else if (adminChoice == 3) {
                                    user.viewAllUsers();
                                }

                                else if (adminChoice == 4) {
                                    break;
                                }
                            }
                        }
                    }
                    break;

                // ---------------- EXIT ----------------
                case 3:
                    System.out.println("Thank you for using Turf Reservation System!");
                    System.exit(0);
            }
        }
    }
}