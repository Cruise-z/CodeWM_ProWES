/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method contains the pure rule logic for score updates.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to
        // calculate and update score based on kills, time, etc.
        // For now, we'll just increment the score as an example.
        score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
}