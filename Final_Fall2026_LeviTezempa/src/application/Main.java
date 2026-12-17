package application;

import java.time.LocalDate;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    private final ServiceBookingDao dao = new ServiceBookingDao();
    private TableView<ServiceBooking> tableView;
    private Label statusLabel;
    private Button btnBookService;
    private Button btnViewBookings;

    @Override
    public void start(Stage primaryStage) {
   
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f6f8;");

    
        HBox headerBox = new HBox();
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(14, 24, 14, 24));
        headerBox.setStyle("-fx-background-color: #1b365d;");

        Label titleLabel = new Label("Vehicle Service Booking System");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");
        headerBox.getChildren().add(titleLabel);
        root.setTop(headerBox);

    
        VBox formContainer = new VBox(12);
        formContainer.setPadding(new Insets(18));
        formContainer.setStyle("-fx-background-color: white; -fx-border-color: #d5dbdb; -fx-border-radius: 6; -fx-background-radius: 6;");

        Label formHeader = new Label("New Service Appointment");
        formHeader.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(10);

        ColumnConstraints labelCol1 = new ColumnConstraints(145);
        ColumnConstraints inputCol1 = new ColumnConstraints(210);
        ColumnConstraints labelCol2 = new ColumnConstraints(145);
        ColumnConstraints inputCol2 = new ColumnConstraints(210);
        formGrid.getColumnConstraints().addAll(labelCol1, inputCol1, labelCol2, inputCol2);

        TextField txtCustomerId = new TextField();
        txtCustomerId.setPromptText("e.g., CUST-102");

        TextField txtCustomerName = new TextField();
        txtCustomerName.setPromptText("Full Name");

        TextField txtPhone = new TextField();
        txtPhone.setPromptText("e.g., 416-555-0199");

        TextField txtVehicleReg = new TextField();
        txtVehicleReg.setPromptText("e.g., XYZ-789");

        TextField txtVehicleModel = new TextField();
        txtVehicleModel.setPromptText("e.g., Honda Civic 2023");

        ComboBox<String> cmbServiceType = new ComboBox<>();
        cmbServiceType.getItems().addAll(
                "Oil Change",
                "Tire Service",
                "Brake Inspection",
                "General Maintenance"
        );
        cmbServiceType.setPromptText("Select Service");
        cmbServiceType.setMaxWidth(Double.MAX_VALUE);

        DatePicker dpAppointmentDate = new DatePicker();
        dpAppointmentDate.setPromptText("Select Date");
        dpAppointmentDate.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> cmbAppointmentTime = new ComboBox<>();
        cmbAppointmentTime.getItems().addAll(
                "08:00 AM", "09:00 AM", "10:00 AM", "11:00 AM",
                "01:00 PM", "02:00 PM", "03:00 PM", "04:00 PM"
        );
        cmbAppointmentTime.setEditable(true);
        cmbAppointmentTime.setPromptText("Select or type time");
        cmbAppointmentTime.setMaxWidth(Double.MAX_VALUE);


        formGrid.add(new Label("Customer ID:"), 0, 0);
        formGrid.add(txtCustomerId, 1, 0);
        formGrid.add(new Label("Vehicle Registration:"), 2, 0);
        formGrid.add(txtVehicleReg, 3, 0);

   
        formGrid.add(new Label("Customer Name:"), 0, 1);
        formGrid.add(txtCustomerName, 1, 1);
        formGrid.add(new Label("Vehicle Make & Model:"), 2, 1);
        formGrid.add(txtVehicleModel, 3, 1);

 
        formGrid.add(new Label("Phone Number:"), 0, 2);
        formGrid.add(txtPhone, 1, 2);
        formGrid.add(new Label("Service Type:"), 2, 2);
        formGrid.add(cmbServiceType, 3, 2);

  
        formGrid.add(new Label("Appointment Date:"), 0, 3);
        formGrid.add(dpAppointmentDate, 1, 3);
        formGrid.add(new Label("Appointment Time:"), 2, 3);
        formGrid.add(cmbAppointmentTime, 3, 3);


        btnBookService = new Button("Book Service");
        btnBookService.setPrefWidth(150);
        btnBookService.setPrefHeight(35);
        btnBookService.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");

        btnViewBookings = new Button("View Bookings");
        btnViewBookings.setPrefWidth(150);
        btnViewBookings.setPrefHeight(35);
        btnViewBookings.setStyle("-fx-background-color: #1b365d; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox buttonRow = new HBox(12, btnBookService, btnViewBookings);
        buttonRow.setAlignment(Pos.CENTER_LEFT);
        buttonRow.setPadding(new Insets(6, 0, 0, 0));

        formContainer.getChildren().addAll(formHeader, formGrid, buttonRow);

  
        VBox tableContainer = new VBox(10);
        tableContainer.setPadding(new Insets(16));
        tableContainer.setStyle("-fx-background-color: white; -fx-border-color: #d5dbdb; -fx-border-radius: 6; -fx-background-radius: 6;");
        VBox.setVgrow(tableContainer, Priority.ALWAYS);

        Label tableHeader = new Label("Saved Service Bookings");
        tableHeader.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(tableView, Priority.ALWAYS);

        TableColumn<ServiceBooking, Integer> colId = new TableColumn<>("Booking ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("bookingId"));

        TableColumn<ServiceBooking, String> colCustId = new TableColumn<>("Customer ID");
        colCustId.setCellValueFactory(new PropertyValueFactory<>("customerId"));

        TableColumn<ServiceBooking, String> colName = new TableColumn<>("Customer Name");
        colName.setCellValueFactory(new PropertyValueFactory<>("customerName"));

        TableColumn<ServiceBooking, String> colPhone = new TableColumn<>("Phone");
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

        TableColumn<ServiceBooking, String> colReg = new TableColumn<>("Vehicle Reg");
        colReg.setCellValueFactory(new PropertyValueFactory<>("vehicleRegistration"));

        TableColumn<ServiceBooking, String> colModel = new TableColumn<>("Make & Model");
        colModel.setCellValueFactory(new PropertyValueFactory<>("vehicleModel"));

        TableColumn<ServiceBooking, String> colService = new TableColumn<>("Service Type");
        colService.setCellValueFactory(new PropertyValueFactory<>("serviceType"));

        TableColumn<ServiceBooking, LocalDate> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));

        TableColumn<ServiceBooking, String> colTime = new TableColumn<>("Time");
        colTime.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));

        tableView.getColumns().addAll(colId, colCustId, colName, colPhone, colReg, colModel, colService, colDate, colTime);
        tableContainer.getChildren().addAll(tableHeader, tableView);

        VBox centerWrapper = new VBox(15, formContainer, tableContainer);
        centerWrapper.setPadding(new Insets(18, 24, 14, 24));
        root.setCenter(centerWrapper);

   
        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(10, 24, 10, 24));
        statusBar.setStyle("-fx-background-color: #eaeded; -fx-border-color: #d5dbdb; -fx-border-width: 1 0 0 0;");

        statusLabel = new Label("Status: Ready.");
        statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        statusBar.getChildren().add(statusLabel);
        root.setBottom(statusBar);

  
        btnBookService.setOnAction(e -> {
            try {
        
                String timeValue = (cmbAppointmentTime.getEditor().getText() != null && !cmbAppointmentTime.getEditor().getText().isBlank())
                        ? cmbAppointmentTime.getEditor().getText()
                        : cmbAppointmentTime.getValue();

                ServiceBooking booking = new ServiceBooking(
                        txtCustomerId.getText(),
                        txtCustomerName.getText(),
                        txtPhone.getText(),
                        txtVehicleReg.getText(),
                        txtVehicleModel.getText(),
                        cmbServiceType.getValue(),
                        dpAppointmentDate.getValue(),
                        timeValue
                );

                btnBookService.setDisable(true);
                setStatus("Saving booking to database...", "#2980b9");

                SaveBookingTask saveTask = new SaveBookingTask(booking, dao, new SaveBookingTask.SaveCallback() {
                    @Override
                    public void onSuccess(int bookingId) {
                        btnBookService.setDisable(false);
                        setStatus("Booking saved successfully! Generated Booking ID: " + bookingId, "#1e8449");
                        txtCustomerId.clear();
                        txtCustomerName.clear();
                        txtPhone.clear();
                        txtVehicleReg.clear();
                        txtVehicleModel.clear();
                        cmbServiceType.setValue(null);
                        dpAppointmentDate.setValue(null);
                        cmbAppointmentTime.setValue(null);
                        cmbAppointmentTime.getEditor().clear();
                        loadBookingsInBackground();
                    }

                    @Override
                    public void onError(String message) {
                        btnBookService.setDisable(false);
                        setStatus(message, "#c0392b");
                    }
                });

                Thread worker = new Thread(saveTask);
                worker.setDaemon(true);
                worker.start();

            } catch (IllegalArgumentException ex) {
                setStatus("Validation Error: " + ex.getMessage(), "#c0392b");
            } catch (Exception ex) {
                setStatus("Unexpected Error: " + ex.getMessage(), "#c0392b");
            }
        });

        btnViewBookings.setOnAction(e -> loadBookingsInBackground());

        Scene scene = new Scene(root, 920, 650);
        primaryStage.setTitle("Vehicle Service Booking System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void loadBookingsInBackground() {
        btnViewBookings.setDisable(true);
        setStatus("Loading saved bookings from database...", "#2980b9");

        LoadBookingsTask loadTask = new LoadBookingsTask(dao, new LoadBookingsTask.LoadCallback() {
            @Override
            public void onSuccess(java.util.List<ServiceBooking> bookings) {
                btnViewBookings.setDisable(false);
                tableView.setItems(FXCollections.observableArrayList(bookings));
                setStatus("Loaded " + bookings.size() + " booking(s) from database.", "#1e8449");
            }

            @Override
            public void onError(String message) {
                btnViewBookings.setDisable(false);
                setStatus(message, "#c0392b");
            }
        });

        Thread worker = new Thread(loadTask);
        worker.setDaemon(true);
        worker.start();
    }

    private void setStatus(String message, String hexColor) {
        statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: " + hexColor + ";");
        statusLabel.setText("Status: " + message);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

