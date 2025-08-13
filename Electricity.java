import java.util.Scanner;

public class Electricity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        double average;
        System.out.println("Enter electricity usage for 12 months:");
        for (int i = 1; i <= 12; i++) {
            System.out.print("Month " + i + ": ");
            int usage = sc.nextInt();
            total += usage;
        }
        average = total / 12.0;
        System.out.println("Total electricity usage: " + total);
        System.out.println("Average usage per month: " + average);
        if (average > 500) {
            System.out.println("High Consumption Alert!");
        }
        sc.close();
    }
}
