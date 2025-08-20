package PlanetWeight;

import java.util.Scanner;

enum Planet {
    MERCURY(0.38),
    VENUS(0.91),
    EARTH(1.00),
    MOON(0.165),
    MARS(0.38),
    JUPITER(2.34),
    SATURN(1.06),
    URANUS(0.92),
    NEPTUNE(1.19);

    private final double gravityRatio;

    Planet(double gravityRatio) {
        this.gravityRatio = gravityRatio;
    }

    public double weightOnPlanet(double earthWeight) {
        return earthWeight * gravityRatio;
    }
}

public class PlanetWeightEnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your weight on Earth (in kg): ");
        double earthWeight = sc.nextDouble();

        System.out.println("\n🌍 Your weight across planets:");
        for (Planet p : Planet.values()) {
            System.out.printf("%-7s : %.2f kg%n", p.name(), p.weightOnPlanet(earthWeight));
        }

        sc.close();
    }
}

