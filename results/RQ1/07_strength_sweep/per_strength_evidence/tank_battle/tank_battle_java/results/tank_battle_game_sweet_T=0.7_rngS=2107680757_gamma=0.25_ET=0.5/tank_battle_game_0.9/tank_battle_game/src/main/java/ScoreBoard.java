/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method implements the pure rule logic for scoring.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex game, this might increment score based on kills, time, etc.
        // For now, we'll just keep the score as is, but this method exists for future expansion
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
     * Sets the score.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}