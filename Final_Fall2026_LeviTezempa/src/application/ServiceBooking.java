package application;

import java.time.LocalDate;

public class ServiceBooking {
    private int bookingId;
    private final String customerId;
    private final String customerName;
    private final String phoneNumber;
    private final String vehicleRegistration;
    private final String vehicleModel;
    private final String serviceType;
    private final LocalDate appointmentDate;
    private final String appointmentTime;


    public ServiceBooking(String customerId, String customerName, String phoneNumber,
                          String vehicleRegistration, String vehicleModel, String serviceType,
                          LocalDate appointmentDate, String appointmentTime) {
        this(0, customerId, customerName, phoneNumber, vehicleRegistration,
             vehicleModel, serviceType, appointmentDate, appointmentTime, true);
    }


    public ServiceBooking(int bookingId, String customerId, String customerName, String phoneNumber,
                          String vehicleRegistration, String vehicleModel, String serviceType,
                          LocalDate appointmentDate, String appointmentTime) {
        this(bookingId, customerId, customerName, phoneNumber, vehicleRegistration,
             vehicleModel, serviceType, appointmentDate, appointmentTime, false);
    }

    private ServiceBooking(int bookingId, String customerId, String customerName, String phoneNumber,
                           String vehicleRegistration, String vehicleModel, String serviceType,
                           LocalDate appointmentDate, String appointmentTime, boolean validateFutureDate) {
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID is required.");
        }
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer Name is required.");
        }
        if (phoneNumber == null || !phoneNumber.trim().matches("^[0-9+\\-()\\s]{7,20}$")) {
            throw new IllegalArgumentException("Phone Number must be 7-20 valid characters (digits, spaces, +, -, or parentheses).");
        }
        if (vehicleRegistration == null || !vehicleRegistration.trim().matches("^[A-Za-z0-9\\-\\s]{2,20}$")) {
            throw new IllegalArgumentException("Vehicle Registration must be 2-20 alphanumeric characters.");
        }
        if (vehicleModel == null || vehicleModel.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle Make and Model is required.");
        }
        if (serviceType == null || serviceType.trim().isEmpty()) {
            throw new IllegalArgumentException("Please select a Service Type.");
        }
        if (appointmentDate == null) {
            throw new IllegalArgumentException("Please select an Appointment Date.");
        }
        if (validateFutureDate && appointmentDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Appointment Date cannot be earlier than today (" + LocalDate.now() + ").");
        }
        if (appointmentTime == null || appointmentTime.trim().isEmpty()) {
            throw new IllegalArgumentException("Please select or enter an Appointment Time.");
        }

        this.bookingId = bookingId;
        this.customerId = customerId.trim();
        this.customerName = customerName.trim();
        this.phoneNumber = phoneNumber.trim();
        this.vehicleRegistration = vehicleRegistration.trim().toUpperCase();
        this.vehicleModel = vehicleModel.trim();
        this.serviceType = serviceType.trim();
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime.trim();
    }

    public int getBookingId() { return bookingId; }
    public String getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getVehicleRegistration() { return vehicleRegistration; }
    public String getVehicleModel() { return vehicleModel; }
    public String getServiceType() { return serviceType; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public String getAppointmentTime() { return appointmentTime; }
}
