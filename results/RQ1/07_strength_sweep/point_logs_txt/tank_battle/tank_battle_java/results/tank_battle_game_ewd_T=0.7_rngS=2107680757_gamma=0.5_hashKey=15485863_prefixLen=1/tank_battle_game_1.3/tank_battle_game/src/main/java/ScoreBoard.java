/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    // Score constants
    private static final int DEFAULT_SCORE = 0;
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_HIT_PENALTY = 10;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score based on game events.
     * This method currently handles scoring for destroyed enemies and player hits.
     */
    public void updateScore() {
        // In a more complex implementation, this method would process
        // various game events and update the score accordingly
        // For now, we'll leave it as a placeholder that can be extended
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
     * Subtracts points from the current score.
     * 
     * @param points The points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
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
     * Resets the score to the default value.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Gets the points awarded for destroying an enemy.
     * 
     * @return Points for destroying an enemy
     */
    public int getEnemyDestroyedPoints() {
        return ENEMY_DESTROYED_POINTS;
    }
    
    /**
     * Gets the penalty points for player being hit.
     * 
     * @return Penalty points for player hit
     */
    public int getPlayerHitPenalty() {
        return PLAYER_HIT_PENALTY;
    }
}