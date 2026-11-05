/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This method should be called after detecting collisions or other game events.
     */
    public void updateScore() {
        // In a more complex implementation, this method might check
        // the current state of the game to determine what to score.
        // For now, we'll just keep the score as is since the actual
        // scoring logic is handled in the collision detection.
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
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
    
    /**
     * Gets the points awarded for destroying an enemy tank.
     * 
     * @return points per enemy destroyed
     */
    public int getPointsPerEnemyDestroyed() {
        return POINTS_PER_ENEMY_DESTROYED;
    }
    
    /**
     * Gets the points deducted for hitting the player tank.
     * 
     * @return points per player hit
     */
    public int getPointsPerPlayerHit() {
        return POINTS_PER_PLAYER_HIT;
    }
}