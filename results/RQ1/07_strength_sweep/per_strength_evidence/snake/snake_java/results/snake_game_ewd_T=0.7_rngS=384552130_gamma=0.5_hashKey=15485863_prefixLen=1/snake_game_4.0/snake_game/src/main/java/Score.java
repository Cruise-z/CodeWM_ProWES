/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int points;

    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }

    /**
     * Updates the score when food is consumed by the snake.
     * Each food item increases the score by a fixed amount.
     */
    public void update() {
        // Increment score by 10 points for each food consumed
        this.points += 10;
    }

    /**
     * Gets the current score.
     * 
     * @return the current score value
     */
    public int getPoints() {
        return this.points;
    }

    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.points = 0;
    }
}