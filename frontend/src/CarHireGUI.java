import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.ArrayList;
import java.io.*;

// GUI class for a car hire system with consistent data to text files
public class CarHireGUI extends Application {
    private MainMenu mainMenu = new MainMenu(); // Placeholder (not used)
    private List<Car> cars = new ArrayList<>(); // List to store cars
    private List<Customer> customers = new ArrayList<>(); // List to store customers
    private List<Booking> bookings = new ArrayList<>(); // List to store bookings

    // File paths for data persistence, same as MainMenu
    private static final String CARS_FILE = "data/cars.txt";
    private static final String CUSTOMERS_FILE = "data/customers.txt";
    private static final String BOOKINGS_FILE = "data/bookings.txt";

    // Color scheme constants for consistent UI styling
    private final String PRIMARY_COLOR = "#3498db";
    private final String SECONDARY_COLOR = "#2ecc71";
    private final String ACCENT_COLOR = "#e74c3c";
    private final String LIGHT_BG = "#ecf0f1";
    private final String DARK_TEXT = "#2c3e50";

    @Override
    public void start(Stage primaryStage) {
        // Load data from files at startup
        loadCarsFromFile();
        loadCustomersFromFile();
        loadBookingsFromFile();

        primaryStage.setTitle("Car Hire System - UEL CN5004 Rental");

        // Create main layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + LIGHT_BG + ";");

        // Create tabbed interface
        TabPane tabPane = new TabPane();
        tabPane.setStyle("-fx-background-color: " + PRIMARY_COLOR + ";");
        tabPane.setTabMinWidth(120);
        tabPane.setTabMinHeight(40);

        // tabs for different functionalities also use emojis
        Tab carTab = createStyledTab("🚗 Car Management", createCarManagementTab());
        Tab bookingTab = createStyledTab("📅 Booking Management", createBookingManagementTab());
        Tab viewTab = createStyledTab("👀 View Information", createViewInformationTab());
        tabPane.getTabs().addAll(carTab, bookingTab, viewTab);

        // header with title
        Label header = new Label("UEL-CN5004 Car Hire System");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        header.setTextFill(Color.web(DARK_TEXT));
        HBox headerBox = new HBox(header);
        headerBox.setPadding(new Insets(20));
        headerBox.setStyle("-fx-background-color: " + PRIMARY_COLOR + ";");

        // styled exit button
        Button exitButton = createStyledButton("Exit", ACCENT_COLOR);
        exitButton.setOnAction(e -> {
            // Save data to files before exiting
            saveCarsToFile();
            saveCustomersToFile();
            saveBookingsToFile();
            primaryStage.close();
        });
        exitButton.setStyle("-fx-font-size: 14px; -fx-padding: 10 20;");

        // footer with exit button
        HBox footer = new HBox(exitButton);
        footer.setPadding(new Insets(15));
        footer.setStyle("-fx-background-color: " + PRIMARY_COLOR + ";");
        footer.setAlignment(javafx.geometry.Pos.CENTER);

        // Setting up layout components
        root.setTop(headerBox);
        root.setCenter(tabPane);
        root.setBottom(footer);


        Scene scene = new Scene(root, 900, 650);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // this Saves the cars list to a CSV file
    private void saveCarsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CARS_FILE))) {
            for (Car car : cars) {
                writer.write(car.getCarID() + "," + car.getModel() + "," + car.getType() + "," +
                        car.getFuelType() + "," + car.getPricePerDay() + "," +
                        car.getMileage() + "," + car.isAvailable());
                writer.newLine();
            }
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to save cars to file: " + e.getMessage());
        }
    }

    // this will Loads the cars list from a CSV file
    private void loadCarsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(CARS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    Car car = new Car(parts[0], parts[1], parts[2], parts[3],
                            Double.parseDouble(parts[4]), Double.parseDouble(parts[5]),
                            Boolean.parseBoolean(parts[6]));
                    cars.add(car);
                }
            }
        } catch (IOException e) {

            cars = new ArrayList<>();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid data format in cars file: " + e.getMessage());
            cars = new ArrayList<>();
        }
    }

    // this will Savecs the customers list to a CSV file
    private void saveCustomersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CUSTOMERS_FILE))) {
            for (Customer customer : customers) {
                writer.write(customer.getName() + "," + customer.getPhoneNumber() + "," +
                        customer.getLicenseNumber());
                writer.newLine();
            }
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to save customers to file: " + e.getMessage());
        }
    }

    // this wioll Loads the customers list from a CSV file
    private void loadCustomersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Customer customer = new Customer(parts[0], parts[1], parts[2]);
                    customers.add(customer);
                }
            }
        } catch (IOException e) {

            customers = new ArrayList<>();
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid data format in customers file: " + e.getMessage());
            customers = new ArrayList<>();
        }
    }

    // this will Saves the bookings list to a CSV file
    private void saveBookingsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking booking : bookings) {
                writer.write(booking.getCarID() + "," + booking.getCustomerName() + "," +
                        booking.getStartDate() + "," + booking.getEndDate() + "," +
                        booking.getTotalCost());
                writer.newLine();
            }
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to save bookings to file: " + e.getMessage());
        }
    }


    private void loadBookingsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKINGS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    // Find car to get pricePerDay
                    Car car = findCarByID(parts[0]);
                    double pricePerDay = car != null ? car.getPricePerDay() : 0;
                    Booking booking = new Booking(parts[0], parts[1], LocalDate.parse(parts[2]),
                            LocalDate.parse(parts[3]), pricePerDay);
                    bookings.add(booking);
                }
            }
        } catch (IOException e) {
            // File may not exist on first run; initialize empty list
            bookings = new ArrayList<>();
        } catch (DateTimeParseException | NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid data format in bookings file: " + e.getMessage());
            bookings = new ArrayList<>();
        }
    }

    // this will create a styled, non-closable tab with given title and content
    private Tab createStyledTab(String title, VBox content) {
        Tab tab = new Tab(title);
        tab.setContent(content);
        tab.setClosable(false);
        tab.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        return tab;
    }

    // styled button with hover effects
    private Button createStyledButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: " + color + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 14px; " +
                "-fx-padding: 8 15; " +
                "-fx-background-radius: 5; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        button.setOnMouseEntered(e -> button.setStyle(button.getStyle() + "-fx-cursor: hand; -fx-scale-x: 1.05; -fx-scale-y: 1.05;"));
        button.setOnMouseExited(e -> button.setStyle(button.getStyle().replace("-fx-scale-x: 1.05; -fx-scale-y: 1.05;", "")));
        return button;
    }

    private VBox createCarManagementTab() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: " + LIGHT_BG + ";");

        // Section to add a new car
        GroupBox addCarGroup = new GroupBox("➕ Add New Car");
        GridPane addCarGrid = new GridPane();
        addCarGrid.setHgap(15);
        addCarGrid.setVgap(15);
        addCarGrid.setPadding(new Insets(15));

        // Create input fields for car details
        TextField[] fields = {
                createStyledTextField("Car ID"),
                createStyledTextField("Model"),
                createStyledTextField("Type"),
                createStyledTextField("Fuel Type"),
                createStyledTextField("Price Per Day"),
                createStyledTextField("Mileage")
        };
        CheckBox availableCheck = new CheckBox("Available");
        availableCheck.setStyle("-fx-font-weight: bold;");

        // Add fields to grid
        addCarGrid.addRow(0, new Label("Car ID:"), fields[0]);
        addCarGrid.addRow(1, new Label("Model:"), fields[1]);
        addCarGrid.addRow(2, new Label("Type:"), fields[2]);
        addCarGrid.addRow(3, new Label("Fuel Type:"), fields[3]);
        addCarGrid.addRow(4, new Label("Price Per Day:"), fields[4]);
        addCarGrid.addRow(5, new Label("Mileage:"), fields[5]);
        addCarGrid.addRow(6, new Label("Available:"), availableCheck);

        // Button to add car to list
        Button addCarButton = createStyledButton("Add Car", SECONDARY_COLOR);
        addCarButton.setOnAction(e -> {
            try {
                // Create new car with input values
                Car car = new Car(
                        fields[0].getText(),
                        fields[1].getText(),
                        fields[2].getText(),
                        fields[3].getText(),
                        Double.parseDouble(fields[4].getText()),
                        Double.parseDouble(fields[5].getText()),
                        availableCheck.isSelected()
                );
                cars.add(car);
                showAlert(Alert.AlertType.INFORMATION, "Success", "Car added successfully!");
                clearFields(fields);
                availableCheck.setSelected(false);
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Error", "Invalid number format.");
            }
        });

        addCarGroup.getChildren().addAll(addCarGrid, addCarButton);

        // Section to check available cars
        GroupBox availabilityGroup = new GroupBox("🔍 Check Availability");
        TextArea availabilityArea = createStyledTextArea();
        Button checkAvailabilityButton = createStyledButton("Check Available Cars", PRIMARY_COLOR);
        checkAvailabilityButton.setOnAction(e -> {
            availabilityArea.clear();
            // Use stream to filter and display available cars
            cars.stream()
                    .filter(Car::isAvailable)
                    .forEach(car -> availabilityArea.appendText(car + "\n"));
            if (availabilityArea.getText().isEmpty()) {
                availabilityArea.setText("No available cars.");
            }
        });

        availabilityGroup.getChildren().addAll(availabilityArea, checkAvailabilityButton);
        vbox.getChildren().addAll(addCarGroup, availabilityGroup);
        return vbox;
    }

    // Creates the booking management tab for booking cars
    private VBox createBookingManagementTab() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: " + LIGHT_BG + ";");

        // Section to book a car
        GroupBox bookCarGroup = new GroupBox("🚘 Book a Car");
        GridPane bookCarGrid = new GridPane();
        bookCarGrid.setHgap(15);
        bookCarGrid.setVgap(15);
        bookCarGrid.setPadding(new Insets(15));

        // Create input fields for booking details
        TextField[] fields = {
                createStyledTextField("Car ID"),
                createStyledTextField("Customer Name"),
                createStyledTextField("Phone Number"),
                createStyledTextField("License Number"),
                createStyledTextField("Start Date (YYYY-MM-DD)"),
                createStyledTextField("End Date (YYYY-MM-DD)")
        };

        // Add fields to grid
        bookCarGrid.addRow(0, new Label("Car ID:"), fields[0]);
        bookCarGrid.addRow(1, new Label("Customer Name:"), fields[1]);
        bookCarGrid.addRow(2, new Label("Phone Number:"), fields[2]);
        bookCarGrid.addRow(3, new Label("License Number:"), fields[3]);
        bookCarGrid.addRow(4, new Label("Start Date:"), fields[4]);
        bookCarGrid.addRow(5, new Label("End Date:"), fields[5]);

        // Button to process booking
        Button bookButton = createStyledButton("Book Car", SECONDARY_COLOR);
        bookButton.setOnAction(e -> {
            try {
                String carID = fields[0].getText();
                Car car = findCarByID(carID);
                // Validate car availability
                if (car == null || !car.isAvailable()) {
                    showAlert(Alert.AlertType.ERROR, "Error", "Car not available.");
                    return;
                }

                // Parse and validate dates
                LocalDate startDate = LocalDate.parse(fields[4].getText());
                LocalDate endDate = LocalDate.parse(fields[5].getText());
                if (endDate.isBefore(startDate)) {
                    showAlert(Alert.AlertType.ERROR, "Error", "End date must be after start date.");
                    return;
                }

                try {
                    // Create new customer
                    Customer customer = new Customer(
                            fields[1].getText(),
                            fields[2].getText(),
                            fields[3].getText()
                    );
                    customers.add(customer);

                    // Create new booking
                    Booking booking = new Booking(
                            carID,
                            customer.getName(),
                            startDate,
                            endDate,
                            car.getPricePerDay()
                    );
                    bookings.add(booking);
                    car.setAvailable(false);

                    // Show success message with total cost
                    showAlert(Alert.AlertType.INFORMATION, "Success",
                            "Booking successful!\nTotal: $" + booking.getTotalCost());
                    clearFields(fields);
                } catch (IllegalArgumentException ex) {
                    showAlert(Alert.AlertType.ERROR, "Error", ex.getMessage());
                }
            } catch (DateTimeParseException ex) {
                showAlert(Alert.AlertType.ERROR, "Error", "Invalid date format. Use YYYY-MM-DD.");
            }
        });

        bookCarGroup.getChildren().addAll(bookCarGrid, bookButton);
        vbox.getChildren().add(bookCarGroup);
        return vbox;
    }

    // Creates the view information tab for displaying cars and bookings
    private VBox createViewInformationTab() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: " + LIGHT_BG + ";");

        // Section to view all cars
        GroupBox viewCarsGroup = new GroupBox("🚗 All Cars");
        TextArea carsArea = createStyledTextArea();
        Button viewCarsButton = createStyledButton("View Cars", PRIMARY_COLOR);
        viewCarsButton.setOnAction(e -> {
            carsArea.clear();
            // Display all cars
            cars.forEach(car -> carsArea.appendText(car + "\n"));
            if (carsArea.getText().isEmpty()) {
                carsArea.setText("No cars available.");
            }
        });
        viewCarsGroup.getChildren().addAll(carsArea, viewCarsButton);

        // Section to view all bookings
        GroupBox viewBookingsGroup = new GroupBox("📋 All Bookings");
        TextArea bookingsArea = createStyledTextArea();
        Button viewBookingsButton = createStyledButton("View Bookings", PRIMARY_COLOR);
        viewBookingsButton.setOnAction(e -> {
            bookingsArea.clear();
            // Display all bookings
            bookings.forEach(booking -> bookingsArea.appendText(booking + "\n"));
            if (bookingsArea.getText().isEmpty()) {
                bookingsArea.setText("No bookings available.");
            }
        });
        viewBookingsGroup.getChildren().addAll(bookingsArea, viewBookingsButton);

        vbox.getChildren().addAll(viewCarsGroup, viewBookingsGroup);
        return vbox;
    }

    // Creates a styled text field with a prompt
    private TextField createStyledTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setStyle("-fx-padding: 8; -fx-font-size: 14; -fx-background-radius: 5;");
        return field;
    }

    // Creates a styled, non-editable text area
    private TextArea createStyledTextArea() {
        TextArea area = new TextArea();
        area.setEditable(false);
        area.setPrefHeight(250);
        area.setStyle("-fx-font-family: monospace; -fx-font-size: 14; " +
                "-fx-control-inner-background: #f8f8f8; " +
                "-fx-border-color: #ddd; -fx-border-radius: 5;");
        return area;
    }

    // Finds a car by ID using stream
    private Car findCarByID(String carID) {
        return cars.stream()
                .filter(car -> car.getCarID().equals(carID))
                .findFirst()
                .orElse(null);
    }

    // Displays a styled alert with given type, title, and message
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.setStyle("-fx-background-color: " + LIGHT_BG + ";");
        dialogPane.lookup(".content.label").setStyle("-fx-font-size: 14px; -fx-text-fill: " + DARK_TEXT + ";");
        alert.showAndWait();
    }

    // Clears multiple text fields
    private void clearFields(TextField... fields) {
        for (TextField field : fields) {
            field.clear();
        }
    }

    // Custom VBox for grouping UI elements with a title
    private static class GroupBox extends VBox {
        public GroupBox(String title) {
            setSpacing(15);
            setPadding(new Insets(15));
            setStyle("-fx-background-color: white; " +
                    "-fx-border-color: #ddd; " +
                    "-fx-border-width: 1; " +
                    "-fx-border-radius: 5; " +
                    "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 1);");
            Label titleLabel = new Label(title);
            titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
            getChildren().add(titleLabel);
        }
    }

    // Main method to launch the JavaFX application
    public static void main(String[] args) {
        launch(args);
    }
}