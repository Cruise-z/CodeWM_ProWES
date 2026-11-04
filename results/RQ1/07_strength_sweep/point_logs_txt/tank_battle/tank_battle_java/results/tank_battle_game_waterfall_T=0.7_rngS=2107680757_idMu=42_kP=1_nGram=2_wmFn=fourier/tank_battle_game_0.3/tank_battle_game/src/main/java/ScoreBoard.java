/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic based on collisions detected.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the game score based on collisions detected.
     * 
     * @param collisions array of collision events
     */
    public void updateScore(Collision[] collisions) {
        // For each collision, increase the score
        for (Collision collision : collisions) {
            if (collision != null) {
                // Increase score when an enemy is hit
                if (collision.isEnemyHit()) {
                    this.score += 100;
                }
                // Increase score when player is hit
                else if (collision.isPlayerHit()) {
                    this.score += 50;
                }
            }
        }
    }

    /**
     * Gets the current score of the game.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}