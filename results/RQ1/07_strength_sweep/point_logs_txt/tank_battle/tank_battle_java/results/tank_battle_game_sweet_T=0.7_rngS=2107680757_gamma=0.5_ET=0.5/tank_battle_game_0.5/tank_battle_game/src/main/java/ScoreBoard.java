/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In this simple implementation, score increases when enemies are hit.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed enemies
        // - Update score accordingly
        // - Handle other scoring events
        
        // For now, we'll just increment score for demonstration purposes
        // In a real game, this would be triggered by collision events
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}