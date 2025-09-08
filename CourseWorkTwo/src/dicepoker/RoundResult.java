package dicepoker;

/**
 * Holds the result of a single round of the game.
 * Stores bet, dice rolls and winnings from the round.
 *
 * @author Lin Myat Thu
 */

public class RoundResult {
    private final int bet;
    private final int die1;
    private final int die2;
    private final int winnings;

    public RoundResult(int bet, int die1, int die2, int winnings) {
        this.bet = bet;
        this.die1 = die1;
        this.die2 = die2;
        this.winnings = winnings;
    }

    public int getBet() {
        return bet;
    }

    public int getDie1() {
        return die1;
    }

    public int getDie2() {
        return die2;
    }

    public int getWinnings() {
        return winnings;
    }
}
