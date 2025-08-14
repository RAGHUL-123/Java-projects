import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Bus {
    int busNo;
    String passengerName;
    String seatNumber;

    Bus(int busNo, String passengerName, String seatNumber) {
        this.busNo = busNo;
        this.passengerName = passengerName;
        this.seatNumber = seatNumber;
    }

    public String toString() {
        return busNo + "," + passengerName + "," + seatNumber;
    }
}

public class BusReservation {
    static final String FILE_NAME = "reservations.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bus Reservation System ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Reservations");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Bus Number: ");
                int busNo = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Passenger Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Seat Number: ");
                String seat = sc.nextLine();

                Bus b = new Bus(busNo, name, seat);
                try {
                    saveReservation(b);
                    System.out.println("Ticket booked successfully!");
                } catch (IOException e) {
                    System.out.println("Error saving reservation: " + e.getMessage());
                }
            } 
            else if (choice == 2) {
                try {
                    showReservations();
                } catch (IOException e) {
                    System.out.println("Error reading reservations: " + e.getMessage());
                }
            } 
            else if (choice == 3) {
                break;
            }
        }
        sc.close();
    }

    static void saveReservation(Bus b) throws IOException {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(b.toString() + "\n");
        }
    }

    static void showReservations() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No reservations found.");
            return;
        }
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String[] data = reader.nextLine().split(",");
                System.out.println("Bus No: " + data[0] + " | Name: " + data[1] + " | Seat: " + data[2]);
            }
        }
    }
}
