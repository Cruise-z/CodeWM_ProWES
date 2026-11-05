/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** Points awarded for hitting an enemy tank */
    private static final int ENEMY_HIT_POINTS = 100;
    
    /** Points deducted for being hit by a bullet */
    private static final int PLAYER_HIT_POINTS = -50;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * For now, this method simply increments the score by a fixed amount
     * when called, but can be extended to handle more complex scoring rules.
     */
    public void updateScore() {
        // In a more complex implementation, this could check for specific events
        // like enemy hits, player hits, etc., and update score accordingly
        // For now, we'll just increment the score by a small amount
        this.score += 1;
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
     * Adds points to the current score.
     * 
     * @param points The points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}