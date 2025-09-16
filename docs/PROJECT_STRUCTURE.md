# Project Structure Documentation

## Overview
This document provides a detailed breakdown of the Car Hire Management System project structure, explaining the purpose and relationships between different components.

## Directory Structure

```
CarHireSystem/
├── README.md                 # Main project documentation
├── .gitignore               # Git ignore rules
├── build.sh                 # Build script for both applications
├── run-console.sh           # Script to run console application
├── run-gui.sh              # Script to run GUI application
├── frontend/                # JavaFX GUI Components
│   ├── src/                # Source code for GUI applications
│   │   ├── CarHireGUI.java # Main GUI application (Primary)
│   │   ├── OblongGUI.java  # Sample JavaFX application
│   │   ├── ChangingFace.java # Interactive JavaFX demo
│   │   └── Oblong.java     # Utility class for GUI demos
│   └── resources/          # GUI resources (currently empty)
├── backend/                # Core Business Logic
│   ├── src/               # Source code for backend
│   │   ├── Car.java       # Car entity class
│   │   ├── Customer.java  # Customer entity class
│   │   ├── Booking.java   # Booking entity class
│   │   ├── MainMenu.java  # Console application entry point
│   │   └── Menu.java      # Menu utility class
│   └── data/             # Data persistence files
│       ├── cars.txt      # Car inventory data
│       ├── customers.txt # Customer data
│       └── bookings.txt  # Booking records
└── docs/                 # Documentation
    └── PROJECT_STRUCTURE.md # This file
```

## Component Descriptions

### Frontend Components

#### CarHireGUI.java
- **Purpose**: Main JavaFX GUI application
- **Features**: 
  - Tabbed interface for different functionalities
  - Car management with add/view capabilities
  - Booking management with validation
  - Information viewing with real-time updates
  - Professional styling with hover effects
- **Dependencies**: Uses all backend classes (Car, Customer, Booking)

#### OblongGUI.java
- **Purpose**: Sample JavaFX application demonstrating basic GUI concepts
- **Features**: 
  - Input fields for length and height
  - Calculate button for area and perimeter
  - Text area for displaying results
- **Educational Value**: Shows basic JavaFX components and event handling

#### ChangingFace.java
- **Purpose**: Interactive JavaFX demo application
- **Features**: 
  - Animated face with changing expressions
  - Button controls for different emotions
  - Demonstrates JavaFX shapes and animations
- **Educational Value**: Shows advanced JavaFX concepts

#### Oblong.java
- **Purpose**: Utility class for GUI demos
- **Features**: 
  - Basic geometric calculations
  - Getter/setter methods
  - Area and perimeter calculations

### Backend Components

#### Car.java
- **Purpose**: Car entity class representing a rental vehicle
- **Attributes**:
  - `carID`: Unique identifier
  - `model`: Car model name
  - `type`: Vehicle type (sedan, SUV, etc.)
  - `fuelType`: Fuel type (petrol, diesel, electric)
  - `pricePerDay`: Daily rental rate
  - `mileage`: Current mileage
  - `isAvailable`: Availability status
- **Methods**: Standard getters/setters and toString()

#### Customer.java
- **Purpose**: Customer entity class for rental customers
- **Attributes**:
  - `name`: Customer name
  - `phoneNumber`: Contact number (validated)
  - `licenseNumber`: Driving license number
- **Validation**: Phone number must be 10 digits
- **Methods**: Standard getters/setters and toString()

#### Booking.java
- **Purpose**: Booking entity class for car rentals
- **Attributes**:
  - `carID`: Reference to rented car
  - `customerName`: Customer name
  - `startDate`: Rental start date
  - `endDate`: Rental end date
  - `totalCost`: Calculated total cost
- **Features**: 
  - Automatic cost calculation
  - Long-term rental discount (10% for >7 days)
  - Date validation
- **Methods**: Standard getters/setters and toString()

#### MainMenu.java
- **Purpose**: Console application entry point
- **Features**:
  - Menu-driven interface
  - File I/O operations
  - Data persistence
  - Error handling
- **Menu Options**:
  1. Add new car
  2. View all cars
  3. Book car
  4. View all bookings
  5. Check car availability
  6. Exit and save

#### Menu.java
- **Purpose**: Utility class for console menu operations
- **Features**:
  - Menu display
  - User input handling
  - Input validation

### Data Persistence

#### File Structure
All data is stored in CSV format in the `backend/data/` directory:

- **cars.txt**: Car inventory data
- **customers.txt**: Customer information
- **bookings.txt**: Booking records

#### Data Format
- **Cars**: `carID,model,type,fuelType,pricePerDay,mileage,isAvailable`
- **Customers**: `name,phoneNumber,licenseNumber`
- **Bookings**: `carID,customerName,startDate,endDate,totalCost`

## Build and Run Scripts

### build.sh
- Compiles both frontend and backend applications
- Creates build directories
- Provides error handling and status messages

### run-console.sh
- Runs the console application
- Checks for successful build
- Provides error handling

### run-gui.sh
- Runs the JavaFX GUI application
- Checks for successful build
- Provides error handling

## Design Patterns and Principles

### Object-Oriented Design
- **Encapsulation**: All attributes are private with proper accessors
- **Abstraction**: Clear separation between interface and implementation
- **Inheritance**: Not heavily used, but demonstrates OOP principles
- **Polymorphism**: Method overriding in toString() methods

### Separation of Concerns
- **Model**: Entity classes (Car, Customer, Booking)
- **View**: GUI components and console interface
- **Controller**: MainMenu and CarHireGUI handle user interactions

### Data Persistence
- **File-based Storage**: Simple CSV format for data storage
- **Automatic Loading**: Data loaded on application startup
- **Automatic Saving**: Data saved on application exit

## Error Handling
- **Input Validation**: Phone number format validation
- **Date Validation**: Proper date format checking
- **File I/O**: Exception handling for file operations
- **Number Format**: Validation for numeric inputs

## Future Enhancement Opportunities
- Database integration
- Web-based interface
- Advanced reporting
- Payment processing
- Multi-user authentication
- Mobile application
