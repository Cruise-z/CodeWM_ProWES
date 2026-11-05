/**
 * Score class implements the scoring rules for the Snake game.
 * It handles the updating of the player's score based on game events.
 */
public class Score {
    // Current score of the player
    private int points;

    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }

    /**
     * Updates the score when the snake consumes food.
     * Increments the score by a fixed amount (e.g., 10 points per food).
     */
    public void update() {
        this.points += 10;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getPoints() {
        return this.points;
    }
}