package dicepoker;

/**
 * Represent a high score entry with player name and score.
 *
 * @author Lin Myat Thu
 */
public class HighScoreEntry {
    private final String playerName;
    private final int score;

    public HighScoreEntry(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }
}
