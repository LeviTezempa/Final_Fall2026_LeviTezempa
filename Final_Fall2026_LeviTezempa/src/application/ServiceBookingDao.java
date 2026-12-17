package application;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class ServiceBookingDao {


    private static final String URL = System.getenv().getOrDefault(
            "SERVICE_DB_URL", "jdbc:mysql://localhost:3306/vehicle_service_db");
    private static final String USER = System.getenv().getOrDefault(
            "SERVICE_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault(
            "SERVICE_DB_PASSWORD", "R1v2c3n4l5l6#");

    public int insertBooking(ServiceBooking booking) throws SQLException {
        String sql = "INSERT INTO service_booking " +
                     "(customer_id, customer_name, phone_number, vehicle_registration, vehicle_model, service_type, appointment_date, appointment_time) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, booking.getCustomerId());
            ps.setString(2, booking.getCustomerName());
            ps.setString(3, booking.getPhoneNumber());
            ps.setString(4, booking.getVehicleRegistration());
            ps.setString(5, booking.getVehicleModel());
            ps.setString(6, booking.getServiceType());
            ps.setDate(7, Date.valueOf(booking.getAppointmentDate()));
            ps.setString(8, booking.getAppointmentTime());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        throw new SQLException("Booking inserted, but failed to retrieve generated Booking ID.");
    }

    public List<ServiceBooking> getAllBookings() throws SQLException {
        String sql = "SELECT booking_id, customer_id, customer_name, phone_number, " +
                     "vehicle_registration, vehicle_model, service_type, appointment_date, appointment_time " +
                     "FROM service_booking ORDER BY booking_id DESC";

        List<ServiceBooking> bookings = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                bookings.add(new ServiceBooking(
                        rs.getInt("booking_id"),
                        rs.getString("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("phone_number"),
                        rs.getString("vehicle_registration"),
                        rs.getString("vehicle_model"),
                        rs.getString("service_type"),
                        rs.getDate("appointment_date").toLocalDate(),
                        rs.getString("appointment_time")
                ));
            }
        }
        return bookings;
    }
}
