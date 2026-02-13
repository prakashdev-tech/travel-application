package com.flm;

import java.util.Scanner;

public class TravelApp {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		TravelService travelService = new TravelService();

		while (true) {
			System.out.println("\nTravel Application Menu");
			System.out.println("1. Sign Up");
			System.out.println("2. Sign In");
			System.out.println("3. Book a Trip");
			System.out.println("4. Reschedule Booking");
			System.out.println("5. Check Booking Status");
			System.out.println("6. Exit");
			System.out.print("Choose an option: ");

			int choice = scanner.nextInt();
			scanner.nextLine();
			switch (choice) {
			case 1:
				travelService.signUp(scanner);
				break;
			case 2:
				travelService.signIn(scanner);
				break;
			case 3:
				travelService.bookTrip(scanner);
				break;
			case 4:
				travelService.rescheduleBooking(scanner);
				break;
			case 5:
				travelService.checkBookingStatus(scanner);
				break;
			case 6:
				System.out.println("Thank you for using the Travel App. Have a wonderful journey!");
				return;
			default:
				System.out.println("Invalid choice. Please try again.");
			}
		}
	}
}
