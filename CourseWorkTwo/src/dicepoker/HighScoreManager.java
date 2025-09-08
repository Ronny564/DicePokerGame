package dicepoker;

import java.io.*;
import java.util.*;

/**
 * Manage high scores for the Dice Poker game.
 * Sort and display high scores in table.
 *
 * @author Lin Myat Thu
 */
public class HighScoreManager {
    private final List<HighScoreEntry> scores =  new ArrayList<>();
    private static final String FILE_NAME = "data/highscores.csv";

    /**
     * Constructor for HighScoreManager
     * Loads existing high scores from the CSV file into memory when a new HighScoreManager object is created.
     */
    public HighScoreManager(){
        loadHighScores();
    }
    /**
     * Add a new score entry to the list.
     * @param name
     * @param score
     */
    public void addScore(String name, int score) {
        boolean updated = false;
        for (int i = 0; i < scores.size(); i++) {
            HighScoreEntry entry = scores.get(i);
            if (entry.getPlayerName().equals(name)) {
                scores.set(i, new HighScoreEntry(name, score));
                updated = true;
                break;
            }
        }
        if(!updated){
            scores.add(new HighScoreEntry(name, score));
        }
        sortScores();
        saveHighScores();
    }

    /**
     * Load high scores from CSV file into the scores list.
     * Clears the current list first.
     */
    private void loadHighScores(){
        scores.clear();
        File file = new File(FILE_NAME);
        if(!file.exists()){
            return;
        }
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = br.readLine()) != null){
                String[] fields = line.split(",",2);
                if(fields.length == 2){
                    String name = fields[0].trim();
                    int score = Integer.parseInt(fields[1].trim());
                    scores.add(new HighScoreEntry(name, score));
                }
            }
            sortScores();
        }catch (IOException | NumberFormatException e){
            e.printStackTrace();
        }

    }

    /**
     * Save all current scores to the CSV file.
     */
    private void saveHighScores(){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))){
            for(HighScoreEntry entry : scores){
                bw.write(entry.getPlayerName()+", "+entry.getScore());
                bw.newLine();
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Sort the score list in descending order based on score.
     */
    private void sortScores() {
        Collections.sort(scores, Comparator.comparing(HighScoreEntry::getScore).reversed());
    }

    /**
     * Format and returns the high score table as a String.
     * @return high score table.
     */
    public String displayHighScore(){
        StringBuilder sb = new StringBuilder();
        sb.append("High Scores Leaderboard\n");
        sb.append("-------------------------------------\n");
        sb.append("|Rank | Name    | Bank|\n");
        sb.append("-------------------------------------\n");

        int rank = 1;
        for(HighScoreEntry entry : scores){
            sb.append(String.format("|%-4d|%-16s|£%-6d|\n",rank++,entry.getPlayerName(),entry.getScore()));
        }
        sb.append("-------------------------------------\n");
        return sb.toString();
    }
}
