/**
 * ScoreBoard class keeps track of the game score.
 * This class provides methods to update and retrieve the current score.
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
     * In a more complex implementation, this could handle different types of scoring.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real implementation, this might be called with different parameters
        // to reflect various game events (e.g., destroying an enemy, collecting power-ups)
        this.score += 1;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points the number of points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}