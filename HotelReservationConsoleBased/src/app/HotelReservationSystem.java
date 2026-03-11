package app;

import java.util.Scanner;

import DAO.ReservationDAOImpl;
import DAO.HotelReservationInterface;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HotelReservationInterface reserve = new ReservationDAOImpl();

        System.out.println("Welcome to Hotel Reservation System");

        while (true) {

            System.out.println("\n1. View Available Rooms");
            System.out.println("2. Reserve Room");
            System.out.println("3. View Reservations");
            System.out.println("4. Get Room Number");
            System.out.println("5. Update Reservation");
            System.out.println("6. Cancel Reservation");
            System.out.println("7. Checkout Reservation");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> reserve.viewAvailableRooms();

                case 2 -> {

                    System.out.println("To reserve your Room:");
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String guest = sc.nextLine();

                    System.out.print("Enter Room No: ");
                    int roomNo = sc.nextInt();

                    System.out.print("Enter Contact No: ");
                    long mobile = sc.nextLong();

                    reserve.reserveRoom(guest, roomNo, mobile);
                }

                case 3 -> reserve.viewReservations();

                case 4 -> {

                    sc.nextLine();

                    System.out.println("To get your Room Number:");

                    System.out.print("Enter Name: ");
                    String guest = sc.nextLine();

                    System.out.print("Enter Contact No: ");
                    long mobile = sc.nextLong();

                    reserve.getRoomNumber(guest, mobile);
                }

                case 5 -> {

                    System.out.println("To Update Reservation");

                    System.out.print("Enter Reservation ID: ");
                    int id = sc.nextInt();

                    System.out.println("What do you want to update?");
                    System.out.println("1. Name");
                    System.out.println("2. Contact Number");
                    System.out.println("3. Both");

                    System.out.print("Enter option: ");
                    int option = sc.nextInt();

                    sc.nextLine();

                    String guest = "";
                    long contact = 0;

                    if (option < 1 || option > 3) {
                        System.out.println("Invalid option.");
                        break;
                    }

                    if (option == 1 || option == 3) {
                        System.out.print("Enter new Name: ");
                        guest = sc.nextLine();
                    }

                    if (option == 2 || option == 3) {
                        System.out.print("Enter new Contact Number: ");
                        contact = sc.nextLong();
                    }

                    reserve.updateReservation(id, option, guest, contact);
                }

                case 6 -> {

                    System.out.print("Enter Reservation ID to cancel: ");
                    int id = sc.nextInt();

                    reserve.cancelReservation(id);
                }

                case 7 -> {

                    System.out.print("Enter Reservation ID for checkout: ");
                    int id = sc.nextInt();

                    reserve.checkoutReservation(id);
                }

                case 8 -> {

                    System.out.println("Thanks for using Hotel Reservation System.");
                    System.out.print("Exiting");

                    try {
                        int i = 3;
                        while (i > 0) {
                            System.out.print(".");
                            Thread.sleep(400);
                            i--;
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    System.out.println("\nVisit Again!");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid Choice!");
            }
        }
    }
}