/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * In this implementation, we simply increment the score for each collision detected.
     * This is a placeholder for more complex scoring logic.
     */
    public void updateScore() {
        // Increment score by 10 points for each collision detected
        this.score += 10;
    }

    /**
     * Gets the current score.
     * 
     * @return Current score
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