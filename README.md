# Bus Reservation System (Java + JDBC)

A console-based bus booking project using Java, JDBC, and MySQL. It demonstrates separating the database connection, bus queries, booking queries, and menu flow into small classes.

## Features

- List buses and seat capacity
- Create a booking for a bus and travel date
- Check available capacity for that date before saving
- Store bookings in MySQL using prepared statements

## Requirements

- JDK 17+
- Maven
- MySQL Server

## Database setup

Run `database/schema.sql` in MySQL. It creates the `busresv` database, the `bus` and `booking` tables, and three sample buses.

Set database connection variables before running:

- `BUS_DB_URL` (default: `jdbc:mysql://localhost:3306/busresv`)
- `BUS_DB_USER` (default: `root`)
- `BUS_DB_PASSWORD` (set this to your own local MySQL password)

## Run

```bash
mvn compile
mvn exec:java -Dexec.mainClass=BusResv.BusDemo
```

If Maven's exec plugin is unavailable, run `BusResv.BusDemo` from NetBeans after opening this Maven project and setting the environment variables in the run configuration.

## Attribution

This project structure and feature scope were recreated with reference to the Bus Reservation section of the Logic First Tamil JDBC tutorial: https://youtu.be/EYc5oBLYi24. The tutorial's linked source is https://github.com/LogicFirstTamil/JDBC/tree/main/JDBC/src. Review and adapt the project to match your own implementation before submitting or publishing it.
