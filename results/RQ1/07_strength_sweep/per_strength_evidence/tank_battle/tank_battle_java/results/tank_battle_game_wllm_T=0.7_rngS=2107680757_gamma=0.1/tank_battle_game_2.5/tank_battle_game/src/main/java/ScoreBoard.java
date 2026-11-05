/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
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
     * Updates the game score based on game events.
     * This is a placeholder implementation that increments score
     * when a bullet hits an enemy tank.
     * In a full implementation, this would take into account
     * different types of hits and their point values.
     */
    public void updateScore() {
        // Simple implementation - increment score by 10 for each hit
        // This would typically be called after collision detection
        // and would be more sophisticated in a real game
        this.score += 10;
    }

    /**
     * Gets the current score.
     * 
     * @return current score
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