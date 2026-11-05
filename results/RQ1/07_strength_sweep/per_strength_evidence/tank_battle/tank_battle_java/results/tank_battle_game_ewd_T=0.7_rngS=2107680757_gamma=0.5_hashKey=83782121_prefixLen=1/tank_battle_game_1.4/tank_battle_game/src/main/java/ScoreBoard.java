/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In a real implementation, this would handle scoring logic based on kills, etc.
     */
    public void updateScore() {
        // Simple scoring logic - increase score by 10 for each game tick
        // This is just an example; in a real game, this would be based on kills, time, etc.
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}