/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    // Points awarded for eating food
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Constructor for Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Updates the score when food is consumed.
     * Adds points to the current score.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }

    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getCurrentScore() {
        return this.currentScore;
    }

    /**
     * Resets the score to zero.
     * This method is typically called when starting a new game.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }
}