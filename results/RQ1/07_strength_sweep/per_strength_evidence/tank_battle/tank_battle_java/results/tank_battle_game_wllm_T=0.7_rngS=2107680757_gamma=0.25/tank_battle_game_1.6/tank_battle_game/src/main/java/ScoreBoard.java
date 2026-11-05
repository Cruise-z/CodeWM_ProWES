/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Constants
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method implements the core scoring logic for the tank game.
     * 
     * @param enemiesKilled Number of enemies killed in the current frame
     * @param playerHit Whether the player was hit in the current frame
     */
    public void updateScore(int enemiesKilled, boolean playerHit) {
        // Add points for enemies killed
        this.score += enemiesKilled * POINTS_PER_ENEMY_KILLED;
        
        // Subtract points if player was hit
        if (playerHit) {
            this.score += POINTS_PER_PLAYER_HIT;
        }
    }

    /**
     * Updates the score based on game events with default parameters.
     * This is a convenience method that assumes no enemies killed and player not hit.
     */
    public void updateScore() {
        updateScore(0, false);
    }

    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score to a specific value.
     * 
     * @param score New score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}