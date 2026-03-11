CREATE DATABASE hotel_reservation_db;
USE hotel_reservation_db;

CREATE TABLE rooms (
    room_number INT PRIMARY KEY,
    is_available BOOLEAN NOT NULL DEFAULT TRUE
);

INSERT INTO rooms (room_number) VALUES
(101),(102),(103),(104),(105),
(106),(107),(108),(109),(110),
(111),(112),(113),(114),(115),
(116),(117),(118),(119),(120),
(121),(122),(123),(124),(125),
(126),(127),(128),(129),(130);

CREATE TABLE reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(100) NOT NULL,
    room_number INT,
    contact_number VARCHAR(15) NOT NULL,
    reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ACTIVE','CHECKED_OUT','CANCELLED') DEFAULT 'ACTIVE',
    FOREIGN KEY (room_number) REFERENCES rooms(room_number)
);

SELECT * FROM reservations;
SELECT * FROM rooms;
