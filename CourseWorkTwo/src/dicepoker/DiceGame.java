package dicepoker;


import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the Dice Poker game flow,results and high scores.
 *
 * @author Lin Myat Thu
 */
public class DiceGame {
    //Game constant variable
    private static final int STARTING_BANK = 6;
    private static final int MAX_ROUND = 5;
    private static final int MIN_BET = 1;
    private static final int MAX_BET = 4;

    //Game state variable
    private int bank = STARTING_BANK;  //Player current bank amount
    private int roundPlayed = 0;       //Number of round played
    private String playerName;
    private final List<RoundResult> results = new ArrayList<>();
    private final HighScoreManager highScoreManager = new HighScoreManager();

    /**
     * Start the game by asking playerName and running game.
     * Handle game flow and display each round result and high scores.
     */
    public void startGame(){
        showWelcomeMessage();
        playerName = getPlayerName();
        while (roundPlayed < MAX_ROUND && bank >= MIN_BET){
            JOptionPane.showMessageDialog(null,"Round " + (roundPlayed+1) + "\nCurrent bank: " + bank);

            int maxAllowedBet = Math.min(MAX_BET, bank);
            int bet = getBetAmount(maxAllowedBet);
            playRound(bet);

            //Retrieve the last round result
            RoundResult lastResult = results.get(results.size() - 1);
            showEachRoundResult(roundPlayed+1,lastResult,bet,bank);
            roundPlayed++;
        }
        showSummaryResult();
        updateHighScore();
        showHighScore();
    }

    /**
     * Show welcome message to user.
     */
    private void showWelcomeMessage(){
        String welcomeMessage = "Welcome to the Dice Poker Game!\n" +
                "Rules: \n"+
                "1. You start with £6.\n"+
                "2. You can play up to 5 rounds.\n" +
                "3. Minimum bet: £1 | Maximum bet: £4.\n" +
                "4. Rolling doubles: Win triple your bet.\n" +
                "5. Rolling sequential numbers: Win double your bet.\n" +
                "6. Any other roll: You lose your bet.\n\n" +
                "Good luck and have fun!";
        JOptionPane.showMessageDialog(null,welcomeMessage);
    }

    /**
     * Ask user to enter their name.
     * Keep asking if input is empty.
     * @return playerName
     */
    private String getPlayerName(){
        do{
            playerName = JOptionPane.showInputDialog("Enter your name");
            if(playerName == null || playerName.trim().isEmpty()){
                JOptionPane.showMessageDialog(null, "Name could not be empty, please enter your name");
            }
        }while(playerName == null || playerName.trim().isEmpty());
        return playerName;
    }

    /**
     * Ask user to enter bet amount within allowed range.
     * Keep asking until valid input is give.
     * @param maxAllowedBet
     * @return bet
     */
    private int getBetAmount(int maxAllowedBet){
        int bet = 0;
        String input;

        do{
            input = JOptionPane.showInputDialog("Enter your bet between £1 and £" + maxAllowedBet + " :");
            if(input == null){
                JOptionPane.showMessageDialog(null,"Bet cannot be empty. Please enter a valid amount");
                continue;
            }
            try {
                bet = Integer.parseInt(input);
                if(bet < MIN_BET || bet > maxAllowedBet){
                    JOptionPane.showMessageDialog(null, "Bet must be between £1 and £" + maxAllowedBet + "!");
                    bet = 0;
                }
            }catch(NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Bet must be a number!");
                bet = 0;
            }
        }while (bet == 0);
        return bet;
    }

    /**
     * Play one round of the game by rolling two dice. Calculating winnings and updating bank.
     * Stores round result in the results list
     * @param bet
     */
    private void  playRound(int bet){
        Dice d1 = new Dice();
        Dice d2 = new Dice();
        d1.roll();
        d2.roll();

        int winnings = calculateWinnings(d1.getValue(),d2.getValue(),bet);
        bank += winnings;
        results.add(new RoundResult(bet,d1.getValue(),d2.getValue(),winnings));
    }

    /**
     * Calculate winning based on dice roll value and bet.
     * Equal dice means 3x bet, Sequential dice means 2x bet and else lose bet.
     * @param die1
     * @param die2
     * @param bet
     * @return bet
     */
    private int calculateWinnings(int die1,int die2, int bet){
        if(die1 == die2){
            return bet *3;
        } else if (Math.abs(die1-die2) == 1 ) {
            return bet *2;
        }
        return -bet;
    }

    /**
     * Display the result of single round with dice rolled, bet amount,win or lose amount,current bank and
     * a condition message explaining the outcome.
     * @param roundNumber
     * @param result
     * @param bet
     * @param bank
     */
    private void showEachRoundResult(int roundNumber,RoundResult result, int bet, int bank){
        int die1 = result.getDie1();
        int die2 = result.getDie2();
        int winnings = result.getWinnings();
        String conditionMessage;

        if(die1 == die2){
            conditionMessage = "You Win triple your bet. (Doubles)";
        } else if (Math.abs( die1 - die2 ) == 1) {
            conditionMessage = "You Win double your bet. (Sequential)";
        }else {
            conditionMessage = "You Lose your bet.";
        }
        String title = (winnings > 0 ) ? "You Win! " : "You Lose!";
        String resultStr = (winnings > 0) ? "+£" + winnings : "-£" + Math.abs(winnings);
        String message = String.format(
                "Round %d result:\nDice rolled: %d, %d\nBet: £%d\nRound Result: %s\nBank now: £%d\n\n%s",
                roundNumber, die1, die2, bet, resultStr, bank, conditionMessage
        );
        JOptionPane.showMessageDialog(null,message,title,JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Display a summary table of all round played and final bank amount.
     */
    private void showSummaryResult(){
        StringBuilder sb = new StringBuilder();
        sb.append("|-----------|-------|---------|-----------|\n");
        sb.append("| Round | Bet | Dice   | Result |\n");
        sb.append("|-----------|-------|---------|-----------|\n");

        int round = 1;
        for (RoundResult roundResult : results) {

            sb.append(String.format("| %-9s | %-6d | %2d , %2d | %-10s |\n",
                    "R"+round++ ,
                    roundResult.getBet(),
                    roundResult.getDie1(),
                    roundResult.getDie2(),
                    roundResult.getWinnings()));
        }
        sb.append("|-----------|-------|---------|-----------|\n");
        sb.append("Final Bank Amount: ").append(bank).append("\n");
        sb.append("Gamed ended: ");
        sb.append((bank <= 0 ) ?"You ran out of money. " : "You finished all rounds");

        JOptionPane.showMessageDialog(null, sb.toString(),"Game Result",JOptionPane.INFORMATION_MESSAGE);

    }

    /**
     * Add current player's final bank to the high score list.
     */
    private void updateHighScore(){
        highScoreManager.addScore(playerName, bank);
    }

    /**
     * Displays the current high score table to the player.
     */
    private void showHighScore(){
        JOptionPane.showMessageDialog(null,highScoreManager.displayHighScore(),"High Scores",JOptionPane.INFORMATION_MESSAGE);
    }


}
