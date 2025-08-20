import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter your birthdate (yyyy-MM-dd) or type 'exit' to quit: ");
            String input = sc.nextLine();

            // Exit condition
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Program ended. Bye!");
                break;
            }

            try {
                // Parse the input date
                LocalDate birthDate = LocalDate.parse(input);
                LocalDate today = LocalDate.now();

                // Future date check
                if (birthDate.isAfter(today)) {
                    System.out.println("⚠️ Invalid input! Birthdate cannot be in the future.");
                    continue;
                }

                // Calculate age
                int age = Period.between(birthDate, today).getYears();
                System.out.println("✅ Your age is: " + age + " years.");

            } catch (Exception e) {
                System.out.println("⚠️ Invalid input! Please enter in yyyy-MM-dd format (e.g., 2000-05-19).");
            }

            System.out.println(); // blank line for readability
        }

        sc.close();
    }
}
