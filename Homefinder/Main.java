import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int userId = -1;

        System.out.println("=== Home Finder System ===");

        while (true) {
            System.out.println("1. Register\n2. Login\n3. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Password: ");
                String pass = sc.nextLine();
                if (User.register(name, email, pass))
                    System.out.println(" Registration Successful!");
            } else if (ch == 2) {
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Password: ");
                String pass = sc.nextLine();
                userId = User.login(email, pass);
                if (userId != -1) {
                    System.out.println(" Login Successful!");
                    break;
                } else {
                    System.out.println("Invalid credentials!");
                }
            } else {
                System.out.println("Goodbye!");
                System.exit(0);
            }
        }

        while (true) {
            System.out.println("\n1. Add Property\n2. View Properties\n3. Delete Property\n4. Logout");
            System.out.print("Enter your choice: ");
            int op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Location: ");
                String location = sc.nextLine();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                sc.nextLine();
                System.out.print("Description: ");
                String desc = sc.nextLine();

                Properties.addProperty(title, location, price, desc, userId);

            } else if (op == 2) {
                Properties.viewProperties();

            } else if (op == 3) {
                System.out.print("Enter Property ID to delete: ");
                int pid = sc.nextInt();
                Properties.deleteProperty(pid, userId);

            } else {
                System.out.println("Logged out.");
                break;
            }
        }

        sc.close();
    }
}
