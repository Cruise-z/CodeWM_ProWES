/**
 * Score represents the scoring system in the game.
 * It handles updating and providing the current score.
 */
public class Score {
    // Current score value
    private int currentScore;

    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when the snake eats food.
     * In this simple implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
}