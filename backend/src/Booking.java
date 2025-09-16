// importing to get the local date
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    private String carID;// the car has been booked
    private String customerName;// name of the customer who is booking car
    private LocalDate startDate;// start date
    private LocalDate endDate;// ending date
    private double totalCost;// calculating total price of rental

    // constructor
    public Booking(String carID, String customerName, LocalDate startDate, LocalDate endDate, double pricePerDay) {
        this.carID = carID;
        this.customerName = customerName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = calculateTotalCost(pricePerDay);
    }
    // getter setter method same as car and customer class

    public String getCarID() {
        return carID;
    }

    public void setCarID(String carID) {
        this.carID = carID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
    // calculating total cost of rental and if its more than
    // 7 days it gives you 10% discount
    private double calculateTotalCost(double pricePerDay) {
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        double cost = pricePerDay * days;
        if (days > 7) {
            cost *= 0.9; // 10% discount for long-term rentals
        }
        return cost;
    }

    @Override
    // same converting into string to get the meaningful output
    public String toString() {
        return "Booking{" +
                "carID='" + carID + '\'' +
                ", customerName='" + customerName + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", totalCost=" + totalCost +
                '}';
    }
}