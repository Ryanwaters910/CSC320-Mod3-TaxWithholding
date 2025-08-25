import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatures {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temps = new ArrayList<>();

        // add days
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // get temperatures
        for (String day : days) {
            System.out.print("Enter the temperature for " + day + ": ");
            double t = in.nextDouble();
            temps.add(t);
        }

        in.nextLine(); // clear leftover newline

        // user menu
        while (true) {
            System.out.print("Type a day name, or type WEEK, or type EXIT: ");
            String choice = in.nextLine().trim();

            if (choice.equalsIgnoreCase("EXIT")) {
                break;
            } else if (choice.equalsIgnoreCase("WEEK")) {
                double sum = 0;
                for (int i = 0; i < days.size(); i++) {
                    System.out.println(days.get(i) + ": " + temps.get(i));
                    sum += temps.get(i);
                }
                double avg = sum / temps.size();
                System.out.println("Weekly average: " + avg);
            } else {
                int index = -1;
                for (int i = 0; i < days.size(); i++) {
                    if (days.get(i).equalsIgnoreCase(choice)) {
                        index = i;
                        break;
                    }
                }
                if (index != -1) {
                    System.out.println(days.get(index) + ": " + temps.get(index));
                } else {
                    System.out.println("Invalid entry. Try again.");
                }
            }
        }

        System.out.println("Goodbye");
        in.close();
    }
}