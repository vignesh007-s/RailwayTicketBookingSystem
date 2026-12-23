
import java.util.Scanner;

class Railway {
    int availableSeats = 10;

    void bookTicket(String name, int seats) throws Exception {

        if (seats <= 0) {
            throw new Exception("Invalid seat number!");
        }

        if (seats > availableSeats) {
            throw new Exception("Not enough seats available!");
        }

        availableSeats -= seats;

        System.out.println("\nTicket Booked Successfully!");
        System.out.println("Passenger Name: " + name);
        System.out.println("Seats Booked: " + seats);
        System.out.println("Remaining Seats: " + availableSeats);
    }

    void cancelTicket(String name, int seats) throws Exception {

        if (seats <= 0) {
            throw new Exception("Invalid cancellation!");
        }

        availableSeats += seats;

        System.out.println("\nTicket Cancelled Successfully!");
        System.out.println("Passenger Name: " + name);
        System.out.println("Cancelled Seats: " + seats);
        System.out.println("Available Seats: " + availableSeats);
    }

    void checkSeats() {
        System.out.println("\nAvailable Seats: " + availableSeats);
    }
}

class Passenger extends Railway {

    String name;

    Passenger(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Passenger: " + name);
    }
}

public class Railway_Ticket_Booking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Passenger p = null;
        int choice;

        do {
            System.out.println("\n===== RAILWAY BOOKING SYSTEM =====");
            System.out.println("1. Enter Passenger Details");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Check Available Seats");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Passenger Name: ");
                        String name = sc.nextLine();

                        p = new Passenger(name);

                        System.out.println("Passenger Details Saved!");
                        break;

                    case 2:
                        if (p == null) {
                            throw new Exception("Enter passenger details first!");
                        }

                        System.out.print("Enter number of seats: ");
                        int seats = sc.nextInt();

                        p.bookTicket(p.name, seats);
                        break;

                    case 3:
                        if (p == null) {
                            throw new Exception("Enter passenger details first!");
                        }

                        System.out.print("Enter seats to cancel: ");
                        int cancel = sc.nextInt();

                        p.cancelTicket(p.name, cancel);
                        break;

                    case 4:
                        if (p == null) {
                            System.out.println("No passenger details entered.");
                        } else {
                            p.checkSeats();
                        }
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

            finally {
                System.out.println("------------------------------");
            }

        } while (true);

        // Close scanner after menu exits
    }
}