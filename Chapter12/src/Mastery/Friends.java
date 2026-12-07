package Mastery;

import java.util.Scanner;

public class Friends {
    public static void main(String[] args) {
        FriendsDB db = new FriendsDB();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n1. Add a friend.");
            System.out.println("2. Display friends by last name.");
            System.out.println("3. Display friends by first name.");
            System.out.println("4. Find a friend.");
            System.out.println("5. Delete a friend.");
            System.out.println("6. Quit.");
            System.out.print("Enter choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                scanner.next();
                continue;
            }

            switch (choice) {
                case 1:
                    db.addFriend();
                    break;
                case 2:
                    db.displayFriends(0);
                    break;
                case 3:
                    db.displayFriends(1);
                    break;
                case 4:
                    System.out.print("First name: ");
                    String fNameFind = scanner.nextLine();
                    System.out.print("Last name: ");
                    String lNameFind = scanner.nextLine();
                    db.findFriend(fNameFind, lNameFind);
                    break;
                case 5:
                    System.out.print("First name: ");
                    String fNameDel = scanner.nextLine();
                    System.out.print("Last name: ");
                    String lNameDel = scanner.nextLine();
                    db.deleteFriend(fNameDel, lNameDel);
                    break;
                case 6:
                    db.update();
                    System.out.println("Database updated. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose between 1 and 6.");
            }
        }
        scanner.close();
    }
}
