/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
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
     * Updates the score when the snake consumes food.
     * In this implementation, each food consumption adds 10 points.
     */
    public void update() {
        this.value += 10;
    }

    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.value = 0;
    }
}