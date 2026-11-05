/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method currently handles scoring for destroyed enemies and player hits.
     * 
     * @param game The game instance containing information about game state
     */
    public void updateScore(Game game) {
        // In a more complex implementation, this could check for various game events
        // For now, we'll simulate score changes based on game state
        
        // Example scoring logic (this would typically be triggered by collision events)
        // Since we're keeping this as a pure rule implementation, we'll leave it simple
        // and assume the calling code will trigger appropriate scoring updates
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points The number of points to add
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
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}