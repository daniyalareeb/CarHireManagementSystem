import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// i have created many method to keep the code clean
// and its alsoo not overlaping and i have less chance of getting errors
public class MainMenu {
    private static final String CARS_FILE = "data/cars.txt"; // all the car store in cars.txt
    private static final String CUSTOMERS_FILE = "data/customers.txt";// all the customer detail will be store here.
    private static final String BOOKINGS_FILE = "data/bookings.txt";// all the booking stores info store here
    private static List<Car> cars = new ArrayList<>();// list of all car object
    private static List<Customer> customers = new ArrayList<>();// list of all customer object
    private static List<Booking> bookings = new ArrayList<>();// list of all booking object

    public static void main(String[] args) {
        loadCarsFromFile();
        loadCustomersFromFile();
        loadBookingsFromFile();

        // we use while loop to conintue giving option again and
        // again for invalid input

        while (true) {
            Menu.displayMenu();
            int choice = Menu.getUserChoice();
            switch (choice) {
                case 1:
                    addNewCar();
                    break;
                case 2:
                    viewAllCars();
                    break;
                case 3:
                    bookCar();
                    break;
                case 4:
                    viewAllBookings();
                    break;
                case 5:
                    checkCarAvailability();
                    break;
                case 6:
                    saveCarsToFile();
                    saveCustomersToFile();
                    saveBookingsToFile();
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    // add new car to the system will all those details
    private static void addNewCar() {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter car ID: ");
            String carID = input.nextLine();
            System.out.print("Enter model: ");
            String model = input.nextLine();
            System.out.print("Enter type: ");
            String type = input.nextLine();
            System.out.print("Enter fuel type: ");
            String fuelType = input.nextLine();
            System.out.print("Enter price per day: ");
            double pricePerDay = Double.parseDouble(input.nextLine());
            System.out.print("Enter mileage: ");
            double mileage = Double.parseDouble(input.nextLine());
            System.out.print("Is the car available (true/false): ");
            boolean isAvailable = Boolean.parseBoolean(input.nextLine());

            Car car = new Car(carID, model, type, fuelType, pricePerDay, mileage, isAvailable);
            cars.add(car);
            System.out.println("Car added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter the correct data types.");
        }
    }
    // list all the cars
    private static void viewAllCars() {
        for (Car car : cars) {
            System.out.println(car);
        }
    }
    // book all available cars if its not available it tell user that its not availabel
    private static void bookCar() {
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Enter car ID: ");
            String carID = input.nextLine();
            Car car = findCarByID(carID);
            if (car == null || !car.isAvailable()) {
                System.out.println("Car not available.");
                return;
            }
            // if the booking car is avialble it take customer detail

            System.out.print("Enter customer name: ");
            String customerName = input.nextLine();
            System.out.print("Enter customer phone number: ");
            String phoneNumber = input.nextLine();
            System.out.print("Enter customer license number: ");
            String licenseNumber = input.nextLine();

            // Validate phone number and create customer
            try {
                Customer customer = new Customer(customerName, phoneNumber, licenseNumber);
                customers.add(customer);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                return;
            }

            System.out.print("Enter start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(input.nextLine());
            System.out.print("Enter end date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(input.nextLine());

            Booking booking = new Booking(carID, customerName, startDate, endDate, car.getPricePerDay());
            bookings.add(booking);
            car.setAvailable(false);
            System.out.println("Car booked successfully.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please enter the date in YYYY-MM-DD format.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter the correct data types.");
        }
    }
    // list all booking
    private static void viewAllBookings() {
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }
    // check for car availabiltiy
    private static void checkCarAvailability() {
        for (Car car : cars) {
            if (car.isAvailable()) {
                System.out.println(car);
            }
        }
    }
    // this method will look for car but its id
    // i create a seprate method to make keep it clean
    private static Car findCarByID(String carID) {
        for (Car car : cars) {
            if (car.getCarID().equals(carID)) {
                return car;
            }
        }
        return null;
    }
    // this method save the in cars file.
    private static void saveCarsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CARS_FILE))) {
            for (Car car : cars) {
                writer.write(car.getCarID() + "," + car.getModel() + "," + car.getType() + "," + car.getFuelType() + "," +
                        car.getPricePerDay() + "," + car.getMileage() + "," + car.isAvailable());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving cars to file.");
        }
    }
    // this method will load the data from car file car.txt
    private static void loadCarsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(CARS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Car car = new Car(parts[0], parts[1], parts[2], parts[3], Double.parseDouble(parts[4]),
                        Double.parseDouble(parts[5]), Boolean.parseBoolean(parts[6]));
                cars.add(car);
            }
        } catch (IOException e) {
            System.out.println("Error loading cars from file.");
        }
    }
    // this method will save customer detail to the customer.txt
    private static void saveCustomersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CUSTOMERS_FILE))) {
            for (Customer customer : customers) {
                writer.write(customer.getName() + "," + customer.getPhoneNumber() + "," + customer.getLicenseNumber());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving customers to file.");
        }
    }

    // this method will load the customer data from the file

    private static void loadCustomersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Customer customer = new Customer(parts[0], parts[1], parts[2]);
                customers.add(customer);
            }
        } catch (IOException e) {
            System.out.println("Error loading customers from file.");
        }
    }
    // this method save booking to the file booking.txt

    private static void saveBookingsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking booking : bookings) {
                writer.write(booking.getCarID() + "," + booking.getCustomerName() + "," + booking.getStartDate() + "," +
                        booking.getEndDate() + "," + booking.getTotalCost());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings to file.");
        }
    }
    // this method load booking form file
    private static void loadBookingsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKINGS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Booking booking = new Booking(parts[0], parts[1], LocalDate.parse(parts[2]), LocalDate.parse(parts[3]),
                        Double.parseDouble(parts[4]));
                bookings.add(booking);
            }
        } catch (IOException e) {
            System.out.println("Error loading bookings from file.");
        }
    }
}