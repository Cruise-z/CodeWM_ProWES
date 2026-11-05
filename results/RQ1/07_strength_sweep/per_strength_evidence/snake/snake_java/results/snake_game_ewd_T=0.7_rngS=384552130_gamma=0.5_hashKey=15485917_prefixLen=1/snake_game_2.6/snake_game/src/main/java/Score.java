/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake consumes food.
     * Adds points to the current score based on the predefined points per food.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }

    /**
     * Resets the score to the default initial value.
     * This is typically called at the start of a new game.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Gets the current score.
     * 
     * @return the current score as an integer
     */
    public int getScore() {
        return this.currentScore;
    }
}