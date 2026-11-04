/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score
    private int score;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In this simplified implementation, score increases when an enemy is hit.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex implementation, this method might:
        // - Check for destroyed enemies
        // - Update score based on different event types
        // - Handle special scoring conditions
        
        // For now, we'll just keep track of basic score changes
        // This is a placeholder for more complex scoring logic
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
     * Increases the score by the specified amount.
     *
     * @param points the points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}