/**
 * Score class implements the scoring rules for the Snake game.
 * It handles the updating and tracking of the player's score.
 */
public class Score {
    /** The current score of the player */
    private int points;

    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }

    /**
     * Updates the score when the snake eats food.
     * Increases the score by one point.
     */
    public void update() {
        this.points++;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getPoints() {
        return points;
    }
}