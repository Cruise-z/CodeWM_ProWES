/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    /** The current score of the game */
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
     * For example, when an enemy tank is destroyed, the score increases.
     */
    public void updateScore() {
        // In a more complex implementation, this method might check for
        // various game events and update the score accordingly
        // For now, we'll just increment the score for demonstration purposes
        this.score += 10;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}