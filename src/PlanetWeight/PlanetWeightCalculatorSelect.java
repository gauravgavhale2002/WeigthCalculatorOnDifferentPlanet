package PlanetWeight;

import java.util.*;

public class PlanetWeightCalculatorSelect {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            // Step 1: Input weight
            System.out.print("Enter your weight on Earth (in kg): ");
            double earthWeight = sc.nextDouble();
            sc.nextLine(); // consume newline

            // Step 2: Planet list
            Map<String, Double> planets = new LinkedHashMap<>();
            planets.put("Earth", 1.00);
            planets.put("Moon", 0.165);
            planets.put("Mercury", 0.38);
            planets.put("Venus", 0.91);
            planets.put("Mars", 0.38);
            planets.put("Jupiter", 2.34);
            planets.put("Saturn", 1.06);
            planets.put("Uranus", 0.92);
            planets.put("Neptune", 1.19);

            System.out.println("\n🌍 Available celestial bodies:");
            for (String planet : planets.keySet()) {
                System.out.println("- " + planet);
            }

            // Step 3: Input choice
            System.out.print("\nEnter planet names separated by comma (or type 'all', or 'exit' to quit): ");
            String choice = sc.nextLine().trim();

            if (choice.equalsIgnoreCase("exit")) {
                System.out.println("👋 Exiting program. Goodbye!");
                break; // loop se bahar nikal jao
            }

            if (choice.isEmpty()) {
                System.out.println("⚠️ At least one planet must be chosen!");
            } else if (choice.equalsIgnoreCase("all")) {
                // Show weight on all planets
                System.out.println("\n🌍 Your weight on different celestial bodies:");
                for (Map.Entry<String, Double> entry : planets.entrySet()) {
                    System.out.printf("%-8s : %.2f kg%n", entry.getKey(), earthWeight * entry.getValue());
                }
            } else {
                // Split choices
                String[] selectedPlanets = choice.split(",");
                System.out.println("\n🌍 Your weight on selected celestial bodies:");
                for (String p : selectedPlanets) {
                    String planet = p.trim();
                    if (planets.containsKey(planet)) {
                        double weight = earthWeight * planets.get(planet);
                        System.out.printf("%-8s : %.2f kg%n", planet, weight);
                    } else {
                        System.out.println("❌ Invalid planet: " + planet);
                    }
                }
            }
        }

        sc.close(); // ✅ loop ke bahar close karo
    }
}
