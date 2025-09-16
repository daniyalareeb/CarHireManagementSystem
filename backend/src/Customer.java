public class Customer {
    private String name;// for the name of the customer
    private String phoneNumber;// for customer phone number
    private String licenseNumber;// licence number of customer

    // constructor
    public Customer(String name, String phoneNumber, String licenseNumber) {
        this.name = name;
        setPhoneNumber(phoneNumber); // Use setter to validate phone number
        this.licenseNumber = licenseNumber;
    }
    // GETTER SETTER FOR ALL THE ATTRUBUTES
    // get the name of customer
    public String getName() {
        return name;
    }
    // set name of customer

    public void setName(String name) {
        this.name = name;
    }
    // get the phone number

    public String getPhoneNumber() {
        return phoneNumber;
    }
    // set phone numeer
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits long and contain only numbers.");
        }
        this.phoneNumber = phoneNumber;
    }
    // get the licence number
    public String getLicenseNumber() {
        return licenseNumber;
    }
    // set licence number

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    @Override
    //conver into string
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                '}';
    }
}