package bill;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Store items (predefined)
        Item[] storeItems = {
                new Item(1, "Pen", 20),
                new Item(2, "Book", 50),
        };

        System.out.print("How many items do you want to purchase? ");
        int n = sc.nextInt();

        int[] purchasedIds = new int[n];
        int[] quantities = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Item ID: ");
            purchasedIds[i] = sc.nextInt();

            System.out.print("Enter Quantity: ");
            quantities[i] = sc.nextInt();
        }

        Bill bill = new Bill(purchasedIds, quantities, storeItems);

        double totalAmount = bill.calculateTotal();

        System.out.println("\nTotal Bill Amount = ₹" + totalAmount);

        sc.close();
    }
}
