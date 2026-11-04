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
     * In this implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.points += 10;
    }

    /**
     * Gets the current score.
     * 
     * @return the current score value
     */
    public int getValue() {
        return this.points;
    }
}