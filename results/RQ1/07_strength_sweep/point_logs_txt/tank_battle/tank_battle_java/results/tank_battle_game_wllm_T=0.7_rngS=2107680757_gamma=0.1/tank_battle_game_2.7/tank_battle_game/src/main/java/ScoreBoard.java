/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method implements the scoring logic for the game.
     * For example, when an enemy is destroyed, the player earns points.
     */
    public void updateScore() {
        // Simple scoring implementation
        // In a more complex game, this could check for various events
        // such as enemy destruction, time bonuses, etc.
        this.score += 10; // Add 10 points for each update cycle
    }
    
    /**
     * Gets the current game score.
     *
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}