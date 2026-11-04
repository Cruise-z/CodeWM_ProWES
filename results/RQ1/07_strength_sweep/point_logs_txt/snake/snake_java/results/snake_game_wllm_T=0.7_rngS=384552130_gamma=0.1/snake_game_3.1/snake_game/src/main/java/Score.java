/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks the player's score and provides methods to update it.
 */
public class Score {
    /** The current score of the player */
    private int points;

    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }

    /**
     * Updates the score when the snake eats food.
     * In this basic implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.points += 10;
    }

    /**
     * Gets the current score.
     *
     * @return The current points
     */
    public int getPoints() {
        return points;
    }
}