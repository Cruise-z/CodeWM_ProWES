/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score value.
 */
public class Score {
    // Current score value
    private int value;

    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }

    /**
     * Updates the score by adding the specified points.
     *
     * @param points The points to add to the current score
     */
    public void update(int points) {
        this.value += points;
    }

    /**
     * Gets the current score value.
     *
     * @return The current score
     */
    public int getValue() {
        return this.value;
    }
}