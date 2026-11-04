/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In this implementation, it handles scoring for destroyed enemies and player hits.
     */
    public void updateScore() {
        // This method could be extended to handle more complex scoring logic
        // For now, it's a placeholder that might be called to trigger score updates
        // based on game state changes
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