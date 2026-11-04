/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method currently increments the score by 10 for each call.
     * In a real game, this would be more sophisticated based on game events.
     */
    public void updateScore() {
        // Increment score by 10 for each update
        // This is a simple implementation - in a real game,
        // this would be updated based on kills, objectives, etc.
        this.score += 10;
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
}