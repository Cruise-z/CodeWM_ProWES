/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;

    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake consumes food.
     * Adds points to the current score based on the defined point system.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }

    /**
     * Resets the score to zero.
     * Called at the beginning of a new game.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}