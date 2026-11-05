/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method handles scoring for destroying enemies and taking damage.
     */
    public void updateScore() {
        // In a more complex implementation, this would process events
        // For now, we'll just keep the score as is
        // In a real game, this would be called after detecting collisions
        // and updating scores accordingly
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
        return score;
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
     * Resets the score to the default value.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}