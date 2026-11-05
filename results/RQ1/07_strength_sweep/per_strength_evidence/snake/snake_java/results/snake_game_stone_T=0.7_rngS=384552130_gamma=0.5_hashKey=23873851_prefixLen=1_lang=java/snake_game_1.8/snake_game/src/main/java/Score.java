/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int points;

    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }

    /**
     * Updates the score when food is consumed.
     * Typically increases the score by a fixed amount.
     */
    public void update() {
        // Increment score by 10 points for each food consumed
        points += 10;
    }

    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getPoints() {
        return points;
    }

    /**
     * Resets the score to zero.
     */
    public void reset() {
        points = 0;
    }
}