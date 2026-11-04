/**
 * ScoreBoard class keeps track of the game score.
 * It updates the score based on game events like destroying enemies.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY = 100;

    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * Currently increments score when an enemy is destroyed.
     */
    public void updateScore() {
        // In a more complex game, this method might handle various scoring events
        // For now, we'll just increment score for each enemy destroyed
        // This is a placeholder implementation
    }

    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}