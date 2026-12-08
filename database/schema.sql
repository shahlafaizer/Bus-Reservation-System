CREATE DATABASE IF NOT EXISTS busresv;
USE busresv;

CREATE TABLE IF NOT EXISTS bus (
    id INT PRIMARY KEY,
    ac BOOLEAN NOT NULL,
    capacity INT NOT NULL
);

CREATE TABLE IF NOT EXISTS booking (
    passenger_name VARCHAR(100) NOT NULL,
    bus_no INT NOT NULL,
    travel_date DATE NOT NULL,
    CONSTRAINT fk_booking_bus FOREIGN KEY (bus_no) REFERENCES bus(id)
);

INSERT INTO bus (id, ac, capacity) VALUES
(1, TRUE, 40), (2, FALSE, 35), (3, TRUE, 30)
ON DUPLICATE KEY UPDATE ac = VALUES(ac), capacity = VALUES(capacity);
