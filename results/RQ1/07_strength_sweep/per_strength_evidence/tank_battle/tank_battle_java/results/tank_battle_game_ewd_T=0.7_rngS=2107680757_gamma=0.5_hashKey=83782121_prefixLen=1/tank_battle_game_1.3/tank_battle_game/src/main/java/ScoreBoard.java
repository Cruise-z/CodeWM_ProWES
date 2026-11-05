/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the score.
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
     * Updates the game score based on game events.
     * This method implements the pure rule logic for score updates.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex implementation, this could check for destroyed tanks,
        // hit bullets, etc., and increment the score accordingly
        this.score += 1;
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
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
}