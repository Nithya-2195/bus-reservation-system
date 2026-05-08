import java.util.Scanner;

public class BusReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalSeats = 10;
        int bookedCount = 0;
        int ticketPrice = 100;

        String[] passengerNames = new String[totalSeats];
        boolean[] seats = new boolean[totalSeats];

        int choice;

        do {

            System.out.println("\n===== BUS RESERVATION SYSTEM =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. View Available Seats");
            System.out.println("4. View Booked Seats");
            System.out.println("5. Total Collection");
            System.out.println("6. Bus Status");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            
            if (choice == 1) {

                if (bookedCount == totalSeats) {
                    System.out.println("Bus is FULL!");
                } else {

                    System.out.print("Enter Passenger Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Seat Number (1-" + totalSeats + "): ");
                    int seatNo = sc.nextInt();

                    if (seatNo < 1 || seatNo > totalSeats) {
                        System.out.println("Invalid Seat Number!");
                    }

                    else if (seats[seatNo - 1]) {
                        System.out.println("Seat already booked!");
                    }

                    else {
                        seats[seatNo - 1] = true;
                        passengerNames[seatNo - 1] = name;
                        bookedCount++;

                        int totalFare = ticketPrice + 10; // GST

                        System.out.println("Ticket Booked Successfully!");
                        System.out.println("Passenger Name : " + name);
                        System.out.println("Seat Number    : " + seatNo);
                        System.out.println("Total Fare     : Rs." + totalFare);
                    }
                }
            }

            
            else if (choice == 2) {

                System.out.print("Enter Seat Number to Cancel: ");
                int seatNo = sc.nextInt();

                if (seatNo < 1 || seatNo > totalSeats) {
                    System.out.println("Invalid Seat Number!");
                }

                else if (seats[seatNo - 1]) {

                    seats[seatNo - 1] = false;
                    passengerNames[seatNo - 1] = null;
                    bookedCount--;

                    System.out.println("Ticket Cancelled Successfully!");
                }

                else {
                    System.out.println("Seat not booked!");
                }
            }

            
            else if (choice == 3) {

                System.out.println("\nAvailable Seats:");

                for (int i = 0; i < totalSeats; i++) {

                    if (!seats[i]) {
                        System.out.println("Seat " + (i + 1));
                    }
                }
            }

            
            else if (choice == 4) {

                System.out.println("\nBooked Seat Details:");

                for (int i = 0; i < totalSeats; i++) {

                    if (seats[i]) {
                        System.out.println("Seat " + (i + 1)
                                + " -> " + passengerNames[i]);
                    }
                }
            }

            
            else if (choice == 5) {

                int totalAmount = bookedCount * (ticketPrice + 10);

                System.out.println("Total Collection: Rs." + totalAmount);
            }

            
            else if (choice == 6) {

                if (bookedCount == totalSeats) {
                    System.out.println("Bus Status : FULL");
                } else {
                    System.out.println("Bus Status : Seats Available");
                    System.out.println("Available Seats : "
                            + (totalSeats - bookedCount));
                }
            }

            
            else if (choice == 7) {

                System.out.println("Thank You!");
            }

            
            else {

                System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
