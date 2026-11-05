/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;
    private static final int POINTS_PER_ENEMY_HIT = -25;

    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method implements the scoring rules for the game.
     */
    public void updateScore() {
        // In a more complex game, this method would analyze game state
        // and update score based on various events like enemy destruction, player hits, etc.
        // For now, we'll keep it simple and just ensure the score remains valid
        // (though no specific scoring logic is implemented in this basic version)
    }

    /**
     * Adds points to the current score.
     * 
     * @param points The points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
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
     * @param score The score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
}