/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // In a more complex implementation, this could handle various scoring events
        // For now, we'll just keep the score as is
        // This method exists to match the design specification
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points The points to add to the score
     */
    public void addScore(int points) {
        this.score += points;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}