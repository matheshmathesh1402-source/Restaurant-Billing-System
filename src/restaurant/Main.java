package restaurant;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Order Number: ");
        int orderNo = sc.nextInt();

        Bill bill = new Bill(orderNo);

        while (true) {

            System.out.println("\n===== RESTAURANT MENU =====");
            System.out.println("1. Add Dish");
            System.out.println("2. Remove Dish");
            System.out.println("3. Search Dish");
            System.out.println("4. Sort By Price");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Dish Id: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Dish Name: ");
                String name = sc.nextLine();

                System.out.print("Price: ");
                double price = sc.nextDouble();
                sc.nextLine();

                System.out.print("Description: ");
                String desc = sc.nextLine();

                bill.addDish(new Dish(id, name, price, desc));

                System.out.println("Dish Added Successfully");
                break;

            case 2:

                System.out.print("Enter Dish Id: ");
                int removeId = sc.nextInt();

                if (bill.removeDish(removeId))
                    System.out.println("Dish Removed");
                else
                    System.out.println("Dish Not Found");

                break;

            case 3:

                System.out.print("Enter Dish Id: ");
                int searchId = sc.nextInt();

                Dish d = bill.search(searchId);

                if (d != null)
                    System.out.println(d);
                else
                    System.out.println("Dish Not Found");

                break;

            case 4:

                bill.sortByPrice();
                System.out.println("Sorted Successfully");
                break;

            case 5:

                try {
                    bill.generateBill();
                    bill.saveBill();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

                break;

            case 6:

                System.out.println("Thank You");
                sc.close();
                System.exit(0);

            default:
                System.out.println("Invalid Choice");

            }

        }

    }

}