package PlanetWeight;

import java.util.Scanner;

public class PlanetWeightCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your weight on Earth (in kg): ");
        double earthWeight = sc.nextDouble();

        // Planet ratios compared to Earth gravity
        double mercury = earthWeight * 0.38;
        double venus = earthWeight * 0.91;
        double moon = earthWeight * 0.165;
        double mars = earthWeight * 0.38;
        double jupiter = earthWeight * 2.34;
        double saturn = earthWeight * 1.06;
        double uranus = earthWeight * 0.92;
        double neptune = earthWeight * 1.19;

        System.out.println("\n🌍 Your weight on different celestial bodies:");
        System.out.println("Earth   : " + earthWeight + " kg");
        System.out.println("Moon    : " + moon + " kg");
        System.out.println("Mercury : " + mercury + " kg");
        System.out.println("Venus   : " + venus + " kg");
        System.out.println("Mars    : " + mars + " kg");
        System.out.println("Jupiter : " + jupiter + " kg");
        System.out.println("Saturn  : " + saturn + " kg");
        System.out.println("Uranus  : " + uranus + " kg");
        System.out.println("Neptune : " + neptune + " kg");

        sc.close();
    }

}
