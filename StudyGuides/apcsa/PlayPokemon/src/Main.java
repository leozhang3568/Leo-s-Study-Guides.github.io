import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public String[] choices = {"Pikachu","Charmander", "Squirtle", "Bulbasuar","Eevee", "Gengar"};
    public void main(String [] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Welcome to Pokémon! Press left arrow and enter to play against a computer, or press right arrow and enter to play two player.");
        String gameChoice = input.nextLine();
        if (gameChoice == "1") {play1();} 
    }
    //Human vs Computer
    public void play1 () {
        ArrayList<Pokemon> hand = new ArrayList<Pokemon>();
        int randIndex = 0;
        for (int i = 0; i < 3; i++) {
            randIndex = (int) ((6) * Math.random())
            hand.add(new Pokemon(choices[randIndex]));
        }
        System.out.println(hand);
    }
}