//
// Guess the number game 2.4
// coded by @LouiTune
// JOptionPane help with StackOverflow
// Don't ask for the complete name or why it is named like this ;)
//
// Please only use if you give credits!
// <3
//

import javax.swing.JOptionPane;

public class GuessNumberInklRandom {

    //main variables
    private int randomNumber; //gets generated in generateNumber()
    private int attempts; //tries you needed
    private int range; //range you are playing with. Set it in setRange()

    //order of running
    public GuessNumberInklRandom() {
        setRange();
        generateNumber();
    }

    //enter the range when you try to make a "new GuessNumberInklRandom"
    private void setRange() {
        while (true) {
            String input = JOptionPane.showInputDialog(
                null,
                "Set the range to play with",
                "Range",
                JOptionPane.QUESTION_MESSAGE
            );

            if (input == null) {
                System.exit(0);
            }

            try {
                int value = Integer.parseInt(input.trim());

                if (value <= 0) {
                    throw new NumberFormatException();
                }

                range = value;
                return;

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Please enter a positive whole number.",
                    "Invalid input",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    //generates the random number with the setted range
    private void generateNumber() {
        randomNumber = (int) (Math.random() * range) + 1;
        attempts = 0;
    }

    //finally starts the game
    public void startGame() {
        while (true) {
            //pane to enter guesses
            String input = JOptionPane.showInputDialog(
                null,
                "Enter a number betwen 1 and " + range + ":",
                "Guess the Number",
                JOptionPane.QUESTION_MESSAGE
            );

            //if you click cancel
            if (input == null) {
                JOptionPane.showMessageDialog(null, "Game canceled");
                break;
            }

            //wrong type of input like String or NULL
            int guess;
            try {
                guess = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Please enter a valid number!",
                    "Error!",
                    JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            //if out of range
            if (guess < 1 || guess > range) {
                JOptionPane.showMessageDialog(
                    null,
                    "The number has to be between 1 and " + range + "!"
                );
                continue;
            }

            //adds an attempt
            attempts++;

            //right number
            if (guess == randomNumber) {
                int option = JOptionPane.showConfirmDialog(
                    null,
                    "Correct!\nTries: " + attempts + "\nNew round?",
                    "You Won!",
                    JOptionPane.YES_NO_OPTION
                );

                //starting new round
                if (option == JOptionPane.YES_OPTION) {
                    setRange();
                    generateNumber();
                } else {
                    JOptionPane.showMessageDialog(null, "Thx for playing");
                    break;
                }

            //wrong number
            } else if (guess < randomNumber) {
                JOptionPane.showMessageDialog(null, "Too low!");
            } else {
                JOptionPane.showMessageDialog(null, "Too high!");
            }
        }
    }

    //starts new round and generates new random number
    public static void main(String[] args) {
        new GuessNumberInklRandom().startGame();
    }
}

//thanks for reading this code :)
//may you learned something out of it
//if you found mistakes or have questions contact me:
//info@louitune.de or louitune.de
//