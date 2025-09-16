public class Car {
    // Attributes this is unique and all are private
    private String carID; // unique for each car
    private String model; // model of the car
    private String type; // type of car (suv,sport,hypercar etc)
    private String fuelType;// fuel type
    private double pricePerDay;// rental price per day
    private double mileage;//
    private boolean isAvailable;// check for car if it is available

    // we create a constructor

    public Car(String carID, String model, String type, String fuelType, double pricePerDay, double mileage, boolean isAvailable) {
        this.carID = carID;
        this.model = model;
        this.type = type;
        this.fuelType = fuelType;
        this.pricePerDay = pricePerDay;
        this.mileage = mileage;
        this.isAvailable = isAvailable;
    }

    // getter and setter for each attributes

    public String getCarID() {
        return carID;
    }

    public void setCarID(String carID) {
        this.carID = carID;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    // it return in menaingful output instead of gibrish
    public String toString() {
        return "Car{" +
                "carID='" + carID + '\'' +
                ", model='" + model + '\'' +
                ", type='" + type + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", pricePerDay=" + pricePerDay +
                ", mileage=" + mileage +
                ", isAvailable=" + isAvailable +
                '}';
    }
}