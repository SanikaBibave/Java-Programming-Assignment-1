import java.util.Scanner;

public class SalesDiscount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int qty, rate;
        double totalAmount = 0, discount = 0, finalAmount;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter quantity for item " + i + ": ");
            qty = sc.nextInt();

            System.out.print("Enter rate for item " + i + ": ");
            rate = sc.nextInt();

            totalAmount = totalAmount + (qty * rate);
        }

        if (totalAmount > 5000) {
            discount = totalAmount * 0.20;
        } else if (totalAmount >= 3000) {
            discount = totalAmount * 0.15;
        } else if (totalAmount >= 1000) {
            discount = totalAmount * 0.08;
        } else {
            discount = 0;
        }

        finalAmount = totalAmount - discount;

        System.out.println("Total Sales Amount = " + totalAmount);
        System.out.println("Discount = " + discount);
        System.out.println("Amount Payable = " + finalAmount);

    }
} 