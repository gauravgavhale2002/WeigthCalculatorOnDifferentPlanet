import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class VotingEligibility_2 {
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
                // Parse birthdate
                LocalDate birthDate = LocalDate.parse(input); // your birthdate
                LocalDate today = LocalDate.now();// today date or current date

                // Calculate age
               int age = Period.between(birthDate, today).getYears();//todays date and birthdate calculate hoga idhar
                 System.out.println(age);
                // Check eligibility



                if (age >= 18) { //ex 30
                    System.out.println("You are " + age + " years old. ✅ Allowed to vote!");
                } else {
                    System.out.println("You are " + age + " years old. ❌ Not allowed to vote.");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Invalid input! Please enter in yyyy-MM-dd format (e.g., 2000-05-19).");
            }

            System.out.println(); // blank line for readability
        }

        sc.close();
    }
}
