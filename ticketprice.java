import java.util.Scanner;

public class ticketprice {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = 200;
        double price = base;

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age < 5) {
            price = 0;
        }
        if (age >= 5 && age <= 18) {
            price = base * 0.60;
        }
        if (age > 60) {
            price = base * 0.70;
        }
        if (age >= 19 && age <= 60) {
            price = base;
        }

        System.out.print("Enter booking day (1=Mon to 7=Sun): ");
        int day = sc.nextInt();

        if (price > 0) {
            if (day >= 1 && day <= 5) {
                price = price * 0.90;
            }
        }

        System.out.println("Final ticket price: ₹" + price);
        sc.close();
    }
}

