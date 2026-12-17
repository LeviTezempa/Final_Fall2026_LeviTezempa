package application;

import java.sql.SQLException;
import java.util.List;
import javafx.application.Platform;

public class LoadBookingsTask implements Runnable {

    public interface LoadCallback {
        void onSuccess(List<ServiceBooking> bookings);
        void onError(String message);
    }

    private final ServiceBookingDao dao;
    private final LoadCallback callback;

    public LoadBookingsTask(ServiceBookingDao dao, LoadCallback callback) {
        this.dao = dao;
        this.callback = callback;
    }

    @Override
    public void run() {
        try {
            List<ServiceBooking> list = dao.getAllBookings();
            Platform.runLater(() -> callback.onSuccess(list));
        } catch (SQLException ex) {
            Platform.runLater(() -> callback.onError("Database error while loading bookings: " + ex.getMessage()));
        } catch (Exception ex) {
            Platform.runLater(() -> callback.onError("Unexpected error: " + ex.getMessage()));
        }
    }
}
