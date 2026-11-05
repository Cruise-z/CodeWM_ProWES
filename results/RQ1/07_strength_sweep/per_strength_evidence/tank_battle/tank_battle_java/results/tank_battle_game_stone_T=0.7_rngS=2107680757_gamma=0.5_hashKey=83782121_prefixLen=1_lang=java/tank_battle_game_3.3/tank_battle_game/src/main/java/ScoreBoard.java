/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score increment per enemy hit
    private static final int ENEMY_HIT_SCORE = 100;
    
    // Score increment per player hit
    private static final int PLAYER_HIT_SCORE = -50;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In this implementation, it increases score when enemies are hit.
     * 
     * @param enemyHit true if an enemy was hit, false otherwise
     * @param playerHit true if the player was hit, false otherwise
     */
    public void updateScore(boolean enemyHit, boolean playerHit) {
        if (enemyHit) {
            score += ENEMY_HIT_SCORE;
        }
        if (playerHit) {
            score += PLAYER_HIT_SCORE;
        }
    }

    /**
     * Updates the score based on game events.
     * This is a simplified version that just increases score for enemy hits.
     * 
     * @param enemyHit true if an enemy was hit, false otherwise
     */
    public void updateScore(boolean enemyHit) {
        updateScore(enemyHit, false);
    }

    /**
     * Updates the score based on game events.
     * This is a simplified version that just increases score for enemy hits.
     * 
     * @param playerHit true if the player was hit, false otherwise
     */
    public void updateScore(boolean playerHit) {
        updateScore(false, playerHit);
    }

    /**
     * Updates the score with default behavior (only enemy hits count).
     * This method is called from Game class during collision detection.
     */
    public void updateScore() {
        // In a more complex game, this could take parameters to determine what event occurred
        // For now, we'll leave it as a placeholder for future extension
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
     * @param score The new score value
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}