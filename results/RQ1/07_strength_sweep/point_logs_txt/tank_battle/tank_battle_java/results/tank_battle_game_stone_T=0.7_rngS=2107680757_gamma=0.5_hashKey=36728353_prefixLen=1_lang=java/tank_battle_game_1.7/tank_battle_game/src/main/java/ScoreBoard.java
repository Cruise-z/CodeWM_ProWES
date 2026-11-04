/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic based on collisions detected.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_HIT = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Default constructor for ScoreBoard.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on collision information.
     * 
     * @param collisions array indicating which bullets have collided
     */
    public void updateScore(boolean[] collisions) {
        // If no collisions, return early
        if (collisions == null) {
            return;
        }
        
        // Process each collision
        for (boolean hasCollided : collisions) {
            if (hasCollided) {
                // For simplicity, we're awarding points for hitting enemies
                // In a real game, you'd want to distinguish between different types of hits
                this.score += POINTS_PER_ENEMY_HIT;
            }
        }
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