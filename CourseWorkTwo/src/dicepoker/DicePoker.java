package dicepoker;

import javax.swing.*;

/**
 * Main class to start the dice poker game.
 * Allows players to play multiple time by looping the game.
 *
 * @author Lin Myat Thu
 */
public class DicePoker {
    public static void main(String[] args) {
        boolean playAgain;
        do{
            DiceGame game = new DiceGame();
            game.startGame();
            int choice = JOptionPane.showConfirmDialog(null,"Do you want to play again",
                    "Play Again", JOptionPane.YES_NO_OPTION);
            playAgain = choice == JOptionPane.YES_OPTION;
        }while (playAgain);
        JOptionPane.showMessageDialog(null,"Thanks for playing!!");
    }
}
