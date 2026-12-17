package application;

import java.sql.SQLException;

import javafx.application.Platform;

public class SaveBookingTask implements Runnable {

    public interface SaveCallback {
        void onSuccess(int bookingId);
        void onError(String message);
    }

    private final ServiceBooking booking;
    private final ServiceBookingDao dao;
    private final SaveCallback callback;

    public SaveBookingTask(ServiceBooking booking, ServiceBookingDao dao, SaveCallback callback) {
        this.booking = booking;
        this.dao = dao;
        this.callback = callback;
    }

    @Override
    public void run() {
        try {
            int newId = dao.insertBooking(booking);
            Platform.runLater(() -> callback.onSuccess(newId));
        } catch (SQLException ex) {
            Platform.runLater(() -> callback.onError("Database error while saving booking: " + ex.getMessage()));
        } catch (Exception ex) {
            Platform.runLater(() -> callback.onError("Unexpected error: " + ex.getMessage()));
        }
    }
}
