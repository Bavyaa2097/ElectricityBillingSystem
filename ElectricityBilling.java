import java.util.Scanner;

public class ElectricityBilling {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ELECTRICITY BILLING SYSTEM =====");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Electricity Units: ");
        int units = sc.nextInt();

        double bill;

        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = (100 * 1.5) + (units - 100) * 2.5;
        } else {
            bill = (100 * 1.5) + (100 * 2.5)
                    + (units - 200) * 4;
        }

       System.out.println("\n================================");
System.out.println("       ELECTRICITY BILL");
System.out.println("================================");
System.out.println("Customer Name : " + name);
System.out.println("Customer ID   : " + id);
System.out.println("Units Used    : " + units);
System.out.println("--------------------------------");
System.out.printf("Total Amount  : Rs. %.2f%n", bill);
System.out.println("================================");
System.out.println("       Thank You!");
System.out.println("================================");

sc.close();

    }
}