import java.sql.*;
import java.util.*;

class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/CARRENTAL";    
    private static final String USER = "root";
    private static final String PASSWORD = "root123";
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: ");
            return null;
        }
        catch (SQLException e) {
            System.out.println("Database connection failed");
            return null;
        }
    }
}
class loginsystem {
    public static String currentuser; 
    public static String login(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        currentuser = username;
        return getRole(username, password);
    }
    public static String getRole(String username, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Connection is null");
                return null;
            }
            String query = "SELECT ROLE FROM USERS WHERE USERNAME = ? AND PASSWORD = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("ROLE");
            }
        } 
        catch (SQLException e) {
            System.out.println("Login error");
        }
        return null;
    }
}
class CarRentalSystem {
    public static void adminmenu() {
        System.out.println("\n------ ADMIN MENU ------");
        System.out.println("1. Add New Car\n2. Update Car Availability\n3. View Available Cars\n4. View Users\n5. View All Bookings\n6. Logout");
        System.out.print("Enter your choice: ");
    }
    public static void usermenu() {
        System.out.println("\n------ USER MENU ------");
        System.out.println("1. View Available Cars\n2. Rent car\n3. View My Bookings\n4. Logout");
        System.out.print("Enter your choice: ");
    }
    public static void addnewcar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter car model: ");
        String model = sc.nextLine();
        System.out.print("Enter registration number: ");
        String registration = sc.nextLine();
        System.out.print("Enter cost per hour: ");
        double cost = sc.nextDouble();
        String query = "INSERT INTO CARS (MODEL, REGISTRATION, COST) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, model);
            stmt.setString(2, registration);
            stmt.setDouble(3, cost);
            stmt.executeUpdate();
            System.out.println("Car added successfully!");
        } 
        catch (Exception e) {
            System.out.println("Error adding car");
        }
    }
    public static void update(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter car ID: ");
        String id=sc.nextLine();
        System.out.print("Is Available ? (true/false) : ");
        boolean available=sc.nextBoolean();
        String query = "UPDATE CARS SET AVAILABLE = ? WHERE CAR_ID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setBoolean(1, available);
            stmt.setString(2, id);
            stmt.executeUpdate();
            System.out.println("Availability updated successfully!");
        } 
        catch (Exception e) {
            System.out.println("Error updating car");
        }
    }
    public static void viewcar(){
        String query = "SELECT * FROM CARS";
        try (Connection conn = DBConnection.getConnection()){
             PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs=stmt.executeQuery();
            System.out.println("Car_ID\t\tModel\t\tRegistration\t\tCost\t\tAvailable");
            System.out.println("-----------------------------");
            while (rs.next()) {
                String carId = rs.getString("CAR_ID");
                String model = rs.getString("MODEL");
                String registration = rs.getString("REGISTRATION");
                Double cost = rs.getDouble("COST");
                boolean available = rs.getBoolean("AVAILABLE");
                System.out.println(carId +"\t\t"+model +"\t\t\t"+registration+"\t\t"+cost+"\t\t"+available);
            }
        } 
        catch (Exception e) {
            System.out.println("Error");
        }
    }
    public static void viewuser(){
        String query = "SELECT ID, USERNAME FROM USERS WHERE ROLE = 'USER'";
        try (Connection conn = DBConnection.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs=stmt.executeQuery();
            System.out.println("ID\tUSERNAME");
            System.out.println("-----------------------------");
            while (rs.next()) {
                String Id = rs.getString("ID");
                String username = rs.getString("USERNAME");

                System.out.println(Id +"\t"+username );
            }
        } 
        catch (Exception e) {
            System.out.println("Error");
        }
    }
    public static void viewbooking(){
        String query = "SELECT * FROM  BOOKING";
        try (Connection conn = DBConnection.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs=stmt.executeQuery();
            System.out.println("ID\tUSER_ID\tCAR_ID\tRENT_DATE\tRETURN_DATE");
            System.out.println("----------------------------------------------------------");
            while (rs.next()) {
                String id = rs.getString("ID");
                String userid = rs.getString("USER_ID");
                String carid = rs.getString("CAR_ID");
                java.sql.Date rentdate = rs.getDate("RENT_DATE");
                java.sql.Date returndate = rs.getDate("RETURN_DATE");

                System.out.println(id +"\t"+userid+"\t"+carid+"\t"+rentdate+"\t"+returndate);
            }
        } 
        catch (Exception e) {
            System.out.println("Error");
        }
    }
    public static String getuser(String username) {
    String query = "SELECT ID FROM USERS WHERE USERNAME = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, username);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getString("ID");
        }
    } 
    catch (Exception e) {
        System.out.println("Error fetching user ID.");
    }
        return null;
    }
    public static void rentcar(String username){
        Scanner sc = new Scanner(System.in);
        viewcar();
        System.out.print("Enter Car Id : ");
        String carid = sc.nextLine();
        String query = "INSERT INTO BOOKING (USER_ID, CAR_ID, RENT_DATE, RETURN_DATE) VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 2 DAY))";
        try (Connection conn = DBConnection.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, getuser(username));
            stmt.setString(2, carid);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.print("hi");
                generate_invoice(getLatestBookingId());
            } 
            else {
                System.out.println("Booking failed.");
            }
        }
        catch (Exception e) {
            System.out.println("Error"+e.getMessage());
        }
    }
    public static int getLatestBookingId(){
    String query = "SELECT ID FROM BOOKING ORDER BY ID DESC LIMIT 1";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        if (rs.next()) {
            return rs.getInt("ID");
        }
    } catch (Exception e) {
        System.out.println("Error fetching booking ID");
    }
    return -1;
}
    public static void generate_invoice(int bookingId){
        String query = "SELECT b.ID, u.USERNAME, c.MODEL, c.COST, b.RENT_DATE, b.RETURN_DATE " +
                   "FROM BOOKING b " +
                   "JOIN USERS u ON b.USER_ID = u.ID " +
                   "JOIN CARS c ON b.CAR_ID = c.CAR_ID " +
                   "WHERE b.ID = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query)){
        stmt.setInt(1, bookingId);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            String invoiceId = rs.getString("ID");
            String username = rs.getString("USERNAME");
            String model = rs.getString("MODEL");
            double costPerDay = rs.getDouble("COST");
            java.sql.Date rentDate = rs.getDate("RENT_DATE");
            java.sql.Date returnDate = rs.getDate("RETURN_DATE");
            long diffMillis = returnDate.getTime() - rentDate.getTime();
            long days = Math.max(1, diffMillis / (1000 * 60 * 60 * 24));
            double totalCost = costPerDay * days;
            System.out.println("====== CAR RENTAL INVOICE ======");
            System.out.println("Booking ID   : " + invoiceId);
            System.out.println("Customer     : " + username);
            System.out.println("Car Model    : " + model);
            System.out.println("Rent Date    : " + rentDate);
            System.out.println("Return Date  : " + returnDate);
            System.out.println("Days Rented  : " + days);
            System.out.println("Cost/Day     : Rs." + costPerDay);
            System.out.println("Total Amount : Rs." + totalCost);
            System.out.println("================================");
        } 
        else {
            System.out.println("No booking found with ID: " + bookingId);
        }
    }
    catch (Exception e) {
        System.out.println("Error generating invoice: ");
    }
}
    public static void viewmybooking(String username){
        String query = "SELECT * FROM BOOKING WHERE USER_ID = ?";
        try (Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, getuser(username));
            ResultSet rs = stmt.executeQuery();
            System.out.println("BookingID\tCarID\tRentDate\tReturnDate");
            System.out.println("--------------------------------------------------------");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                String bookingId = rs.getString("ID");
                String carId = rs.getString("CAR_ID");
                java.sql.Date rentDate = rs.getDate("RENT_DATE");
                java.sql.Date returnDate = rs.getDate("RETURN_DATE");
                System.out.println(bookingId + "\t\t" + carId + "\t" + rentDate + "\t" + returnDate);
            }
            if (!hasData) {
                System.out.println("No bookings found for user: " + username);
            }
        } 
        catch (Exception e) {
            System.out.println("Error viewing bookings");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String role = loginsystem.login();
        String username = loginsystem.currentuser;
        boolean running = true;

        if (role == null) {
            System.out.println("Login failed. Exiting...");
            return;
        }

        if (role.equals("ADMIN")) {
            while (running) {
                adminmenu();
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        addnewcar();
                        break;
                    case  2:
                        update();
                        break;
                    case 3:
                        viewcar();
                        break;
                    case 4:
                        viewuser();
                        break;
                    case 5:
                        viewbooking();
                        break;
                    case 6:
                        running = false;
                        System.out.println("Logging out...");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } 
        else {
            while (running) {
                usermenu();
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        viewcar();
                        break;
                    case 2:
                        rentcar(username);
                        break;
                    case 3:
                        viewmybooking(username);
                        break;
                    case 4:
                        running = false;
                        System.out.println("Logging out...");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        }
    }
}