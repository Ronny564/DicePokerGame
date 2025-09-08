package dicepoker;

import java.util.Random;

/**
 * Represent a standard 6-sided die.
 * Responsible for rolling and returning the die's value
 *
 * @author  Lin Myat Thu
 */
public class Dice {
  private int value;
  private final Random rand = new Random();

    /**
     * Roll the dice to get a random between number 1 and 6.
     */
  public void roll(){
      value = rand.nextInt(6) + 1;
  }

  public int getValue(){
      return value;
  }

}
