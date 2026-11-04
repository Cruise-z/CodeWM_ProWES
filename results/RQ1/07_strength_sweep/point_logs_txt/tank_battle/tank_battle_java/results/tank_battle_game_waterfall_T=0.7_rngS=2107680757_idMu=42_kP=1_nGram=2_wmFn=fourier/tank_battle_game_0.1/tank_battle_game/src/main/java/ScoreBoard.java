/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and managing the score based on game events.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Update the score based on game events.
     * In a real implementation, this method would be called when events occur
     * such as hitting an enemy or destroying a bullet.
     */
    public void updateScore() {
        // In a real game, this would be updated based on game events
        // For now, we'll just increment the score for demonstration purposes
        this.score++;
    }

    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Set the score to a specific value.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}