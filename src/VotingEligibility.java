import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: User birthdate input
        System.out.print("Enter your birthdate (yyyy-MM-dd): ");
        String input = sc.nextLine();

        // Step 2: Parse into LocalDate
        LocalDate birthDate = LocalDate.parse(input);

        // Step 3: Get current date
        LocalDate today = LocalDate.now();

        // Step 4: Calculate age
        int age = Period.between(birthDate, today).getYears();

        // Step 5: Check eligibility
        if (age >= 18) {
            System.out.println("You are " + age + " years old. ✅ Allowed to vote!");
        } else {
            System.out.println("You are " + age + " years old. ❌ Not allowed to vote.");
        }

        sc.close();
    }
}
