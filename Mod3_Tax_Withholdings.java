import java.util.Scanner;

public class Mod3_Tax_Withholdings {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double taxRate;
        double totalIncome = 0.0;
        double totalWithholding = 0.0;

        System.out.print("Enter number of weeks: ");
        int weeks = scanner.nextInt();

        System.out.print("Enter your filing status (single or married): ");
        String status = scanner.next().toLowerCase();

        if (status.equals("single")) {
            taxRate = 0.22;
        } else {
            taxRate = 0.30;
        }

        for (int i = 1; i <= weeks; i++) {
            System.out.print("Enter income for week " + i + ": ");
            double income = scanner.nextDouble();

            double withholding = income * taxRate;
            totalIncome += income;
            totalWithholding += withholding;
        }

        double averageWithholding = totalWithholding / weeks;
        System.out.printf("Average weekly tax withholding: $%.2f\n", averageWithholding);

        scanner.close();
    }
}