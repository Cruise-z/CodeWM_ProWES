/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor initializes the score board with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score based on game events.
     * In a more complex system, this would handle scoring for kills, bonuses, etc.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a real game, this might increase score when enemies are destroyed
        // or decrease when player loses health
    }
    
    /**
     * Gets the current score.
     *
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the score to a specific value.
     *
     * @param score New score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     *
     * @param points Points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}