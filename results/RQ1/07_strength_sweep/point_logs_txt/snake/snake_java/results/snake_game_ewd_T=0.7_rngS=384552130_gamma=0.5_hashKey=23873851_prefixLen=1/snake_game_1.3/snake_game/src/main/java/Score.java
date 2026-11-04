/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score tracking and updating based on game events.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when the snake eats food.
     * Adds points to the current score.
     */
    public void update() {
        currentScore += POINTS_PER_FOOD;
    }

    /**
     * Resets the score to zero.
     */
    public void reset() {
        currentScore = 0;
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