/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when the snake consumes food.
     * Adds the predetermined points to the current score.
     */
    public void update() {
        currentScore += POINTS_PER_FOOD;
    }

    /**
     * Gets the current score.
     *
     * @return the current score as an integer
     */
    public int getCurrentScore() {
        return currentScore;
    }

    /**
     * Resets the score to zero.
     * This is typically called when restarting the game.
     */
    public void reset() {
        currentScore = 0;
    }
}