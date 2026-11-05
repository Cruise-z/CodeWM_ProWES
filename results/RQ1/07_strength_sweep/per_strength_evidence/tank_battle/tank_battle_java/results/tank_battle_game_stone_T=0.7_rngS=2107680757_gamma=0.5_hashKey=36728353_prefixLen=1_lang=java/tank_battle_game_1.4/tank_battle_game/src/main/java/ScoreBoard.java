/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the game score based on game events.
     * In a real implementation, this method would be called when events occur
     * such as hitting an enemy or destroying a tank.
     */
    public void updateScore() {
        // For now, we just increment the score
        // In a real game, this would be more complex and based on game events
        this.score += 1;
    }
    
    /**
     * Get the current score.
     *
     * @return current game score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}