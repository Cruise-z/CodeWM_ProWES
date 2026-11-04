/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score.
     * 
     * @param points The points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Updates the game score with a default value of 10 points.
     */
    public void updateScore() {
        this.updateScore(10);
    }
    
    /**
     * Gets the current game score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}