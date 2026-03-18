import java.util.Scanner;

public class Converter {
    public static void main(String[] args) {
        Scanner sc_Aliyeva = new Scanner(System.in);
        String choice;

        do {
            System.out.println("\n--- NUMBER SYSTEM CONVERTER ---");
            System.out.println("A. Convert from any system to decimal");
            System.out.println("B. Convert from decimal to another system");
            System.out.println("W. Exit");
            System.out.print("Enter your choice: ");
            choice = sc_Aliyeva.next().toUpperCase();

            if (choice.equals("A")) {
                System.out.print("Enter the number: ");
                String number = sc_Aliyeva.next();
                System.out.print("Enter the base (e.g., 2, 8, 16): ");
                int base = sc_Aliyeva.nextInt();

                int decimalResult = Integer.parseInt(number, base);
                System.out.println("Result in Decimal: " + decimalResult);

            } else if (choice.equals("B")) {
                System.out.print("Enter the decimal number: ");
                int decimalNum = sc_Aliyeva.nextInt();
                System.out.print("Enter the target base (e.g., 2, 8, 16): ");
                int targetBase = sc_Aliyeva.nextInt();

                String result = Integer.toString(decimalNum, targetBase).toUpperCase();
                System.out.println("Result in base " + targetBase + ": " + result);

            } else if (!choice.equals("W")) {
                System.out.println("Invalid choice! Please try again.");
            }

        } while (!choice.equals("W"));

        System.out.println("Program terminated.");
        sc_Aliyeva.close();
    }
}
