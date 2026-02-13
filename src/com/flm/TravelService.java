package com.flm;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class TravelService {

	public void signUp(Scanner scanner) {
		System.out.println("\nSign Up");
		System.out.print("Enter username: ");
		String username = scanner.nextLine();
		System.out.print("Enter password: ");
		String password = scanner.nextLine();

		try (Connection conn = JdbcConnection.getConnection();
				PreparedStatement stmt = conn
						.prepareStatement("INSERT INTO users (username, password) VALUES (?, ?)");) {

			stmt.setString(1, username);
			stmt.setString(2, password);
			stmt.executeUpdate();
			System.out.println("Sign-up successful!");
		} catch (SQLException e) {
			System.err.println("Error during sign-up: " + e.getMessage());
		}
	}

	public void signIn(Scanner scanner) {
		System.out.println("\nSign In");
		System.out.print("Enter username: ");
		String username = scanner.nextLine();
		System.out.print("Enter password: ");
		String password = scanner.nextLine();

		try (Connection conn = JdbcConnection.getConnection();
				PreparedStatement stmt = conn
						.prepareStatement("SELECT * FROM users WHERE username = ? AND password = ?");) {

			stmt.setString(1, username);
			stmt.setString(2, password);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				System.out.println("Sign-in successful! Welcome, " + username + ".");
			} else {
				System.out.println("Invalid username or password.");
			}
		} catch (SQLException e) {
			System.err.println("Error during sign-in: " + e.getMessage());
		}
	}

	public void bookTrip(Scanner scanner) {
		System.out.println("\nBook a Trip");
		System.out.print("Enter your username: ");
		String username = scanner.nextLine();
		System.out.print("Enter destination: ");
		String destination = scanner.nextLine();
		System.out.print("Enter travel date (YYYY-MM-DD): ");
		String travelDate = scanner.nextLine();

		try (Connection conn = JdbcConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(
						"INSERT INTO bookings (username, destination, travel_date) VALUES (?, ?, ?)");) {

			stmt.setString(1, username);
			stmt.setString(2, destination);
			stmt.setDate(3, Date.valueOf(travelDate));
			stmt.executeUpdate();
			System.out.println("Booking successful!");
		} catch (SQLException e) {
			System.err.println("Error during booking: " + e.getMessage());
		}
	}

	public void rescheduleBooking(Scanner scanner) {
		System.out.println("\nReschedule Booking");
		System.out.print("Enter your username: ");
		String username = scanner.nextLine();
		System.out.print("Enter booking ID: ");
		int bookingId = scanner.nextInt();
		scanner.nextLine(); // Consume newline
		System.out.print("Enter new travel date (YYYY-MM-DD): ");
		String newDate = scanner.nextLine();

		try (Connection conn = JdbcConnection.getConnection();
				PreparedStatement stmt = conn
						.prepareStatement("UPDATE bookings SET travel_date = ? WHERE id = ? AND username = ?");) {

			stmt.setDate(1, Date.valueOf(newDate));
			stmt.setInt(2, bookingId);
			stmt.setString(3, username);
			int rowsUpdated = stmt.executeUpdate();

			if (rowsUpdated > 0) {
				System.out.println("Booking rescheduled successfully!");
			} else {
				System.out.println("No booking found with the provided details.");
			}
		} catch (SQLException e) {
			System.err.println("Error during rescheduling: " + e.getMessage());
		}
	}

	public void checkBookingStatus(Scanner scanner) {
		System.out.println("\nCheck Booking Status");
		System.out.print("Enter your username: ");
		String username = scanner.nextLine();

		try (Connection conn = JdbcConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement("SELECT * FROM bookings WHERE username = ?");) {

			stmt.setString(1, username);
			ResultSet rs = stmt.executeQuery();

			System.out.println("\nYour Bookings:");
			while (rs.next()) {
				int id = rs.getInt("id");
				String destination = rs.getString("destination");
				Date travelDate = rs.getDate("travel_date");
				System.out.printf("Booking ID: %d, Destination: %s, Travel Date: %s\n", id, destination, travelDate);
			}
		} catch (SQLException e) {
			System.err.println("Error fetching booking status: " + e.getMessage());
		}
	}
}
