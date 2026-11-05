/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates when the snake consumes food.
 */
public class Score {
    // Current score value
    private int value;

    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }

    /**
     * Updates the score when the snake consumes food.
     * In this implementation, the score increases by 1 point.
     */
    public void update() {
        this.value += 1;
    }

    /**
     * Gets the current score.
     * 
     * @return Current score value
     */
    public int getValue() {
        return this.value;
    }
}