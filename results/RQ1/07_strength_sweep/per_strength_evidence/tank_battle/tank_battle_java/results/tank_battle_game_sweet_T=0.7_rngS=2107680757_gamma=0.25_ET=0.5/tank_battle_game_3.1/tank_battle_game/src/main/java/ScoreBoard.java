/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;
    
    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the game score based on collision events.
     * This method processes collision data to determine score changes.
     * 
     * @param collisions Array of collision flags, where true indicates a bullet has collided
     */
    public void updateScore(boolean[] collisions) {
        // Process each collision to update score
        for (boolean collision : collisions) {
            if (collision) {
                // For simplicity, we're assuming each collision with an enemy gives points
                // and each hit on player deducts points
                // In a more complex game, this would be more nuanced
                this.score += POINTS_PER_ENEMY_KILLED;
            }
        }
    }
    
    /**
     * Get the current score.
     * 
     * @return The current score value
     */
    public int getScore() {
        return this.score;
    }
}