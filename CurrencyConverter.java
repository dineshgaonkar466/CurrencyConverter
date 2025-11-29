import java.util.Scanner;

public class CurrencyConverter {

    // Exchange rates relative to USD (example rates)
    static double usdToEur = 0.92;
    static double usdToGbp = 0.79;
    static double usdToInr = 84.50;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n=== Currency Converter ===");
            System.out.println("1. USD to EUR");
            System.out.println("2. USD to GBP");
            System.out.println("3. USD to INR");
            System.out.println("4. EUR to USD");
            System.out.println("5. GBP to USD");
            System.out.println("6. INR to USD");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();
            
            if (choice == 7) {
                System.out.println("Thanks for using the converter!");
                break;
            }
            
            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            double result = 0;

            switch (choice) {
                case 1:
                    result = amount * usdToEur;
                    System.out.println(amount + " USD = " + result + " EUR");
                    break;
                case 2:
                    result = amount * usdToGbp;
                    System.out.println(amount + " USD = " + result + " GBP");
                    break;
                case 3:
                    result = amount * usdToInr;
                    System.out.println(amount + " USD = " + result + " INR");
                    break;
                case 4:
                    result = amount / usdToEur;
                    System.out.println(amount + " EUR = " + result + " USD");
                    break;
                case 5:
                    result = amount / usdToGbp;
                    System.out.println(amount + " GBP = " + result + " USD");
                    break;
                case 6:
                    result = amount / usdToInr;
                    System.out.println(amount + " INR = " + result + " USD");
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        } while (true);

        sc.close();
    }
}
