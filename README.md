# Hotel Reservation System (Java + JDBC + MySQL)

A console-based hotel reservation system built using **Java, JDBC, and MySQL**.
This project allows users to manage hotel room bookings through a menu-driven interface.

## Features

* View available rooms
* Reserve a room
* View all reservations
* Get room number using guest details
* Update reservation details
* Cancel reservation
* Checkout reservation

## Technologies Used

* Java
* JDBC
* MySQL

## Database Setup

1. Open MySQL.
2. Run the file `hotel_reservation_db.sql`.
3. Update database credentials in `DBConnection.java`.

## How to Run

1. Compile the project.
2. Run `HotelReservationSystem.java`.
3. Use the menu to perform reservation operations.

## Project Structure
src/
 ├── app
 │   └── HotelReservationSystem.java
 ├── DAO
 │   ├── HotelReservationInterface.java
 │   └── ReservationDAOImpl.java
 └── util
     └── DBConnection.java


## Author
Navya
