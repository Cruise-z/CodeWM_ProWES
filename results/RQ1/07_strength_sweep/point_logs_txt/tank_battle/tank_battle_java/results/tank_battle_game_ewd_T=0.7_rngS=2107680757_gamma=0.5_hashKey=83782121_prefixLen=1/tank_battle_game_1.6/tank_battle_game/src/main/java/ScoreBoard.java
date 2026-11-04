/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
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
     * This method can be extended to handle different scoring rules.
     */
    public void updateScore() {
        // Placeholder for more complex scoring logic
        // Currently, we just increment the score for demonstration
        // In a real implementation, this would be based on game events like kills, time, etc.
        score++;
    }

    /**
     * Gets the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score of the game.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}