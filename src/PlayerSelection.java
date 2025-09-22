// Names: Monia Nijimbere
// ID: 67912028

/*This lab was about building a simple football player management system in Java
The goal was to practice variables, type casting, operators, if/else, switch, nested if,
 and the ternary operator,then combine everything into a final program*/
import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // defining variables
        String name, category, position, lineup, finalDecision;
        int age, jerseyNumber, roundedWeight, roundedHeight;
        double height, weight;
        boolean playerEligible, attacker;
        // accept the input from user of player detail
        System.out.print("Enter Player Name: ");
        name = input.nextLine();
        System.out.print("Enter Age: ");
        age = input.nextInt();
        System.out.print("Enter Height in meters: ");
        height = input.nextDouble();
        System.out.print("Enter Weight in pounds: ");
        weight = input.nextDouble();
        System.out.print("Enter Jersey Number: ");
        jerseyNumber = input.nextInt();
        // converting the constant
        final double pound_to_kg= 0.45359237;
        final int meter_to_cm= 100;

        // Convert values
        double weightInKg = weight * pound_to_kg ;
        double heightInCm = height * meter_to_cm;
        roundedWeight = (int) weightInKg;
        roundedHeight = (int) heightInCm;

       // categorizing player by considering age
        if (age < 20) {
            category = "Rising Star";
        } else if (age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }

        // Assign Position by using suitch with break
        switch (jerseyNumber) {
            case 1: position = "Goalkeeper"; break;
            case 2: case 5: position = "Defender"; break;
            case 6: case 8: position = "Midfielder"; break;
            case 7: case 11: position = "Winger"; break;
            case 9: position = "Striker"; break;
            case 10: position = "Playmaker"; break;
            default: position = "Unknown"; break;
        }

        // to check the attacker
        attacker = (jerseyNumber == 7 || jerseyNumber == 9 || jerseyNumber == 10 || jerseyNumber == 11);

        // Eligibility chek
        playerEligible = (age >= 18 && age <= 35 && roundedWeight < 90);

        // Nested If for Lineup Decision
        if (age >= 20 && age <= 30) {
            if (roundedWeight < 80) {
                lineup = "Starting lineup";
            } else {
                lineup = "Bench";
            }
        } else {
            lineup = "Bench";
        }
        // final decision about the playing team
        finalDecision = playerEligible ? "Play" : "Rest";
        // creating a report
        System.out.println("\n--- Player Report ---");
        System.out.println("Player: " + name);
        System.out.println("Age: " + age + " (" + category + ")");
        System.out.println("Height: " + roundedHeight + " cm");
        System.out.println("Weight: " + roundedWeight + " kg");
        System.out.println("Jersey: " + jerseyNumber);
        System.out.println("Position: " + position);
        System.out.println("Attacker jersey: " + (attacker ? "Yes" : "No"));
        System.out.println("Eligibility: " + (playerEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Lineup Decision: " + lineup);
        System.out.println("Final Decision: " + finalDecision);

        // Unwanted fall
        switch (jerseyNumber) {
            case 2:
                System.out.println("Defender (case 2)");
            case 6:
                System.out.println("Midfielder (case 6)");
            case 7:
                System.out.println("Winger (case 7)");
            default:
                System.out.println("Default (fall-through)");
        }

        // Grouping the cases
        switch (jerseyNumber) {
            case 2: case 5:
                System.out.println("Defender"); break;
            case 6: case 8:
                System.out.println("Midfielder"); break;
            case 7: case 11:
                System.out.println("Winger"); break;
            case 9:
                System.out.println("Striker"); break;
            case 10:
                System.out.println("Playmaker"); break;
            case 1:
                System.out.println("Goalkeeper"); break;
            default:
                System.out.println("Unknown position"); break;
        }

        input.close();
    }
}

