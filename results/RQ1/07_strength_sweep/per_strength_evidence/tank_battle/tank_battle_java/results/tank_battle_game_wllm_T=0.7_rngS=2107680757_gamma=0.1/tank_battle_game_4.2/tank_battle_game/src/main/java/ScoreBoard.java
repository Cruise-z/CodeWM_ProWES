/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Constants
    private static final int DEFAULT_SCORE = 0;
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_DESTROYED_POINTS = 50;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method currently implements a basic scoring system where
     * points are awarded for destroying enemies and deducted for 
     * destroying the player.
     * 
     * In a more complex implementation, this could handle various game events
     * like power-ups, special achievements, etc.
     */
    public void updateScore() {
        // This is a placeholder for more complex scoring logic
        // In a real implementation, this might:
        // - Check for destroyed enemies and award points
        // - Check for player destruction and deduct points
        // - Handle other game events
        // For now, we'll just keep the score as is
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
     * Sets the score to a specific value.
     * 
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Awards points for destroying an enemy tank.
     * 
     * @param points the points to award
     */
    public void awardEnemyDestroyedPoints(int points) {
        this.score += points;
    }

    /**
     * Deducts points for player destruction.
     * 
     * @param points the points to deduct
     */
    public void deductPlayerDestroyedPoints(int points) {
        this.score -= points;
    }

    /**
     * Resets the score to the default value.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}