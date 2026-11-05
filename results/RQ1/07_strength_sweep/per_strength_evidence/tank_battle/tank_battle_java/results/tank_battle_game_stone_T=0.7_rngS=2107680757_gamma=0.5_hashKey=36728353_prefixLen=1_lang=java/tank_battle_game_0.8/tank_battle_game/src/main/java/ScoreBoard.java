/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when tanks are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real game, this would be triggered by specific events like tank destruction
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
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}