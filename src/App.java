import java.util.Scanner;
import java.util.HashMap;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Try to guess the number I'm thinking of between 1 and 100.");

        Scanner input = new Scanner(System.in);
        int numberToGuess = new Random().nextInt(100) + 1;
        int chances = 0;

        System.out.println("Please select the difficulty level:\r\n" + //
                        "1. Easy (10 chances)\r\n" + //
                        "2. Medium (5 chances)\r\n" + //
                        "3. Hard (3 chances)");
        HashMap<String, Integer> difficultyLevels = new HashMap<>();
        difficultyLevels.put("1", 10);
        difficultyLevels.put("2", 5);
        difficultyLevels.put("3", 3);

        do {
            String difficulty = input.nextLine();
            if (difficultyLevels.containsKey(difficulty)) {
                chances = difficultyLevels.get(difficulty);
                System.out.println("Great! You have selected the " + difficultyLevels.get(difficulty) + " chance difficulty level.\nLet's start the game!");
                break;
            } else {
                System.out.println("Invalid difficulty level. Please enter 1 for Easy, 2 for Medium, or 3 for Hard.");
            }
        } while (true);


        for (int guessCount = 1; guessCount <= chances; guessCount++) {
            System.out.println("Enter your guess:");
            int userGuess = input.nextInt();
            int remainingChances = chances - guessCount;

            if(numberToGuess > userGuess) {
                System.out.println("The number is higher than " + userGuess + ", try another guess.");
            } else if(numberToGuess < userGuess) {
                System.out.println("The number is lower than " + userGuess + ", try another guess.");
            } else {
                System.out.println("Congratulations! You guessed the correct number in " + guessCount + " attempts!");
                break;
            }

            if(remainingChances > 0) {
                System.out.println("Chances remaining: " + remainingChances);
            } else if(remainingChances == 0) {
                System.out.println("Sorry, you've used all your chances. The number was: " + numberToGuess);
            }
        }
        input.close();
    }
}
