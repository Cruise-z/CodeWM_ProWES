/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In a simplified implementation, increases score when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this method would calculate score based on:
        // - Number of enemies destroyed
        // - Time survived
        // - Special achievements
        // For this implementation, we'll just increment score for demonstration
        
        // Example scoring logic (can be expanded)
        score += 10; // Award 10 points for each update (simplified)
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = 0;
    }
}