/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In this simplified implementation, it increases score when enemies are killed
     * and decreases score when player is hit.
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
     * Updates the score with default values (no enemies killed, player not hit).
     * This method is called when no specific events occur.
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
}