# 🚗 Car Hire Management System

A comprehensive Java-based car rental management system developed for UEL CN5004 course, featuring both console-based and JavaFX GUI interfaces.

## 📋 Project Overview

This project implements a complete car hire management system with the following features:
- **Car Management**: Add, view, and manage car inventory
- **Customer Management**: Handle customer information and validation
- **Booking System**: Process car rentals with automatic cost calculation
- **Data Persistence**: File-based storage for all data
- **Dual Interface**: Both console and JavaFX GUI applications

## 🏗️ Project Structure

```
CarHireSystem/
├── frontend/                 # JavaFX GUI Components
│   ├── src/
│   │   ├── CarHireGUI.java  # Main GUI application
│   │   ├── OblongGUI.java   # Sample JavaFX application
│   │   ├── ChangingFace.java # Interactive JavaFX demo
│   │   └── Oblong.java      # Utility class for GUI
│   └── resources/           # GUI resources (images, styles)
├── backend/                 # Core Business Logic
│   ├── src/
│   │   ├── Car.java         # Car entity class
│   │   ├── Customer.java    # Customer entity class
│   │   ├── Booking.java     # Booking entity class
│   │   ├── MainMenu.java    # Console application entry point
│   │   └── Menu.java        # Menu utility class
│   └── data/               # Data persistence files
│       ├── cars.txt        # Car inventory data
│       ├── customers.txt   # Customer data
│       └── bookings.txt    # Booking records
└── docs/                   # Documentation
```

## 🚀 Features

### Core Functionality
- ✅ **Car Inventory Management**
  - Add new cars with complete details
  - View all cars in inventory
  - Check car availability status
  - Update car information

- ✅ **Customer Management**
  - Customer registration with validation
  - Phone number validation (10 digits)
  - License number tracking

- ✅ **Booking System**
  - Car rental booking with date validation
  - Automatic cost calculation
  - Long-term rental discounts (10% for >7 days)
  - Real-time availability updates

- ✅ **Data Persistence**
  - CSV file-based storage
  - Automatic data loading on startup
  - Data saving on application exit

### User Interfaces

#### 1. Console Application (`MainMenu.java`)
- Text-based menu system
- Command-line interface
- Suitable for system administration

#### 2. JavaFX GUI Application (`CarHireGUI.java`)
- Modern, intuitive graphical interface
- Tabbed navigation system
- Real-time data updates
- Professional styling with hover effects

## 🛠️ Technologies Used

- **Java 8+**: Core programming language
- **JavaFX**: GUI framework for desktop applications
- **Java Time API**: Date handling and calculations
- **File I/O**: Data persistence and management
- **Object-Oriented Programming**: Clean, maintainable code structure

## 📦 Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- JavaFX runtime (included with JDK 11+)

### Running the Applications

#### Console Application
```bash
# Navigate to backend directory
cd backend/src

# Compile the application
javac *.java

# Run the console application
java MainMenu
```

#### JavaFX GUI Application
```bash
# Navigate to frontend directory
cd frontend/src

# Compile the application
javac *.java

# Run the GUI application
java CarHireGUI
```

## 📊 Data Format

### Car Data (`cars.txt`)
```
carID,model,type,fuelType,pricePerDay,mileage,isAvailable
CAR001,Toyota Camry,Sedan,Petrol,50.0,15000.0,true
```

### Customer Data (`customers.txt`)
```
name,phoneNumber,licenseNumber
John Doe,1234567890,DL123456789
```

### Booking Data (`bookings.txt`)
```
carID,customerName,startDate,endDate,totalCost
CAR001,John Doe,2024-01-15,2024-01-20,250.0
```

## 🎯 Usage Examples

### Adding a New Car
1. **Console**: Select option 1 from main menu
2. **GUI**: Navigate to "Car Management" tab → Fill form → Click "Add Car"

### Making a Booking
1. **Console**: Select option 3 from main menu
2. **GUI**: Navigate to "Booking Management" tab → Fill booking form → Click "Book Car"

### Viewing Information
1. **Console**: Select options 2, 4, or 5 from main menu
2. **GUI**: Navigate to "View Information" tab → Click respective buttons

## 🔧 Development Notes

### Code Quality Features
- **Encapsulation**: All class attributes are private with proper getters/setters
- **Validation**: Input validation for phone numbers and dates
- **Error Handling**: Comprehensive exception handling
- **Clean Code**: Well-commented, readable code structure
- **Separation of Concerns**: Clear separation between UI and business logic

### Design Patterns
- **Model-View Separation**: Clear separation between data models and UI
- **File-based Persistence**: Simple, reliable data storage
- **Factory Pattern**: Consistent object creation

## 📈 Future Enhancements

- [ ] Database integration (MySQL/PostgreSQL)
- [ ] Web-based interface
- [ ] Advanced reporting features
- [ ] Payment processing integration
- [ ] Multi-user authentication
- [ ] Mobile application

## 👨‍💻 Author

**Daniyal Areeb**  
University of East London - CN5004 Course  
Computer Science Student

## 📄 License

This project is developed for educational purposes as part of the UEL CN5004 course.

## 🤝 Contributing

This is an academic project. For educational purposes, feel free to:
- Study the code structure
- Suggest improvements
- Use as a reference for similar projects

---

**Note**: This project demonstrates proficiency in Java programming, object-oriented design, file handling, and GUI development using JavaFX.
