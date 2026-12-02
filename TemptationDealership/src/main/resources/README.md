# Car Dealership Application — Part 2

## Project Description

This is a Java console application that allows users to manage a car dealership's inventory, search for vehicles, and process vehicle sales and leases.

This project builds on the original Car Dealership application by adding sales contracts, lease contracts, financing calculations, and contract file storage.

## Features

### Vehicle Inventory Management
- Search vehicles by price range
- Search vehicles by make and model
- Search vehicles by year range
- Search vehicles by color
- Search vehicles by mileage range
- Search vehicles by type
- Display all available vehicles
- Add new vehicles to inventory
- Remove vehicles using their VIN

### Sales and Leasing
- Sell or lease vehicles using their VIN
- Collect customer information
- Calculate sales tax and additional fees
- Calculate monthly financing payments
- Calculate lease costs and monthly payments
- Prevent leasing vehicles older than 3 years
- Automatically remove sold or leased vehicles from inventory
- Save completed contracts to a CSV file

## Technologies Used

- Java 17
- IntelliJ IDEA
- Maven
- Object-Oriented Programming (OOP)
- CSV File Handling

## Project Classes

**Vehicle.java**  
Stores vehicle information such as VIN, year, make, model, color, mileage, and price.

**Dealership.java**  
Manages the vehicle inventory and handles searching, adding, and removing vehicles.

**DealershipFileManager.java**  
Reads and writes dealership inventory information using `inventory.csv`.

**UserInterface.java**  
Displays the application menu and processes user input.

**Program.java**  
Contains the main method that starts the application.

**Contract.java**  
An abstract parent class containing information shared between sales and lease contracts.

**SalesContract.java**  
Calculates vehicle sales prices, taxes, fees, and financing payments.

**LeaseContract.java**  
Calculates vehicle lease prices and monthly payments.

**ContractDataManager.java**  
Saves completed sales and lease contracts to `contracts.csv`.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Make sure Java 17 is configured.
3. Run `Program.java`.
4. Select an option from the console menu.
5. Follow the instructions displayed in the console.

## File Storage

The application uses two CSV files:

- `inventory.csv` — Stores dealership information and available vehicles.
- `contracts.csv` — Stores completed sales and lease contracts.

When a vehicle is added or removed, the inventory file is updated.

When a vehicle is sold or leased, the contract is saved and the vehicle is removed from the available inventory.

## What I Learned

Through this project, I practiced using Java classes, objects, constructors, inheritance, abstract classes, method overriding, and polymorphism.

I also learned how to work with ArrayLists, collect user input, calculate prices and monthly payments, and read and write information to CSV files.

This project helped me better understand how multiple Java classes work together to build a complete application.