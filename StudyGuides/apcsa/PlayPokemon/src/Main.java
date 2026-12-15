import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        String playAgain = "y";
        while (playAgain.equals("y")) {
            System.out.println("\u001B[32m"+"Welcome to Pokémon! Press 1 and enter to play against a computer, or press 2 and enter to play two player."); // \033[0;1m
            String gameChoice = input.nextLine();
            if (gameChoice.equals("1")) {
                play1();
            }
            // else {
            //     play2();
            // }
            System.out.println("\u001B[40m\u001B[36mWould you like to play again? (y/n)");
            playAgain = input.nextLine();
        }
        
    }
    //Human vs Computer
    public static void play1 () {
        String[] choices = {"Pikachu","Charmander", "Squirtle", "Bulbasuar","Eevee", "Gengar"};
        ArrayList<Pokemon> handHuman = new ArrayList<Pokemon>();
        ArrayList<Pokemon> handBot = new ArrayList<Pokemon>();
        int randIndex = 0;

        
        // Human's Cards (and print out)
        System.out.println("Your cards: ");
        for (int i = 0; i < 3; i++) {
            randIndex = (int) ((6) * Math.random());
            handHuman.add(new Pokemon(choices[randIndex]));
        }
        for (int i = 0; i < handHuman.size(); i++) {
            System.out.println(handHuman.get(i));
        }
        System.out.println("\n\n\n\n\n\n\n\n\n");

        // Robot's Cards
        for (int i = 0; i < 3; i++) {
            randIndex = (int) ((6) * Math.random());
            handBot.add(new Pokemon(choices[randIndex]));
        }
        System.out.println("\u001B[37m\u001B[43m"+ "The robot's cards are ready.");
        for (int i = 0; i < handBot.size(); i++) {
            System.out.println("\u001B[32m\u001B[40m"+ handBot.get(i));
        }
        System.out.println("\n\n\n\n\n\n\n\n\n"); 
        Scanner input = new Scanner(System.in);

        // Start play
        boolean cont = true;
        String choice = "";
        while (cont) {
            if (handHuman.size() == 0) {
                cont = false;
                System.out.println("Robot wins!");
            } else if (handBot.size() == 0) {
                cont = false;
                System.out.println("Human wins!");
            }
            System.out.println("\u001B[32m\u001B[40mScore: \nHuman: " + handHuman.size() + ", Bot: " + handBot.size() + ".");

            System.out.println("\u001B[32m\u001B[40mPlayer, you have: \n\n\n");
            for (int i = 0; i < handHuman.size(); i++) {
                System.out.println(handHuman.get(i));
            }
            System.out.println("\n\n\n\n\nPlayer, choose your card (type the character).");
            int indexHuman = 0;
            int index2Human;
            choice = input.nextLine();
            for (int i = 0; i < handHuman.size(); i++) {
                if (handHuman.get(i).getName().equals(choice)) {
                    indexHuman = i;
                }
            }
            System.out.println("\n\n\nNow, choose your attack type: ");
            for (int i = 0; i < handHuman.get(indexHuman).getAttacks().length; ++i) {
                System.out.println(handHuman.get(indexHuman).getAttacks()[i]);
            }
            choice = input.nextLine();
            for (int i = 0; i < handHuman.get(indexHuman).getAttacks().length; i++) {
                if (handHuman.get(indexHuman).getAttacks()[i].equals(choice)) {
                    index2Human = i;
                    break;
                }
            }
            System.out.println("Computer is choosing.");
            int indexBot;
            int index2Bot;
            indexBot = (int) ((handBot.size()) * Math.random());
            System.out.println("Computer chose: "+ handBot.get(indexBot) + "!"); 
            index2Bot = (int) (2*Math.random());
            System.out.println("Computer chose: "+ handBot.get(indexBot).getAttacks()[index2Bot]);
            
            System.out.println("\n\n\u001B[31mFighting!!!");
            
        }
    }
       
}
