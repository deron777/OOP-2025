//Purpose of class :
//Developer Name : Deron Asante-Twum

import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args) {
        System.out.println("----Ashesi Player Selection Program----");
        //declaring variable names for the various data to be obtained from the players.
       String name ;
       int age ;
       double height;
       double weight ;
       int jerseyNumber;
       double pound = 0.45359237;
       double meter = 100;
       String category;
       String position;
       String attacker;
       String eligibility;
       String finalStatus;
       String decision = "Bench Player";
       //initializing a new scanner object to accept input from the user
       Scanner input = new Scanner(System.in);
       System.out.println("Enter Player Name : ");
       name = input.nextLine();
       System.out.println("Enter Player's Age : ");
       age = input.nextInt();
       System.out.println("Enter Player's Height(In meters) : ");
       height = input.nextDouble();
       System.out.println("Enter Player's Weight(In pounds): ");
       weight = input.nextDouble();
       System.out.println("Enter Player's Jersey Number : ");
       jerseyNumber = input.nextInt();

       //converting and casting the values of the player's height and weight
       double weightInKilos = weight * pound ;
       int roundedWeightInKilos = (int) weightInKilos;
       double heightInCentimeters = height * meter ;

       // categorizing players based on their age
        if (age< 20)
           category = "Rising Star" ;
        else if (age >= 20 && age <= 30 )
            category = "Prime Player" ;
        else
            category = "Veteran Player";

        //determining the player's position based on jersey number
        switch (jerseyNumber) {
            case 1:
                position = "Goalkeeper";
                break;
            case 2, 3, 4, 5:
                position = "Defender";
                break;
            case 6, 8:
                position = "Midfielder";
                break;
            case 7, 11:
                position = "Winger";
                break;
            case 9:
                position = "Striker";
                break;
            case 10:
                position = "Playmaker";
                break;
            default:
                position = "Player Position could not be determined";
                break;
            }

        // predicting if the player is an attacker
        if (jerseyNumber == 7 ||jerseyNumber == 9 ||jerseyNumber == 10 || jerseyNumber == 11) {
            attacker = "Yes";
        }
        else {
            attacker = "No";
        }

        //determining player's eligibility status based on weight and age ;
        if (age >= 18 && age <= 35 && roundedWeightInKilos < 90 ) {
            eligibility = "Eligible";
        }
        else {
            eligibility = "Not Eligible";
        }

        //making a lineup decision based on eligibility condition
        if (age>=20 && age <= 30) {
            if (roundedWeightInKilos < 80)
                decision = "Start Player";
        }

            else {
            decision = "Bench Player";
        }




        //determining player's lineup status based on eligibility using the ternary condition
        finalStatus = (age >= 18 && roundedWeightInKilos < 90 )
            ? "Play"
            : "Rest" ;

        //Printing the Final Player Report
        System.out.println("----Player Report----");
        System.out.println("Player : " +  name);
        System.out.println("Age : " + age +  "years, Category : "+ category);
        System.out.println("Height : " + heightInCentimeters + "cm");
        System.out.println("Weight : " + roundedWeightInKilos + "kg");
        System.out.println("Jersey Number : " + jerseyNumber);
        System.out.println("Position : " + position);
        System.out.println("Attacker :  " + attacker);
        System.out.println("Eligibility : " + eligibility);
        System.out.println("Lineup Decision : " + decision);
        System.out.println("Final Decision : " + finalStatus);
        System.out.println("Thank You for Using the Ashesi Player Selection Program");















        }
}