/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;

    /**
     * Default constructor initializes the score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when tanks are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // This is a placeholder implementation
        // In a more complex game, this might check for destroyed tanks
        // and increment score accordingly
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
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Adds points to the current score.
     * 
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}