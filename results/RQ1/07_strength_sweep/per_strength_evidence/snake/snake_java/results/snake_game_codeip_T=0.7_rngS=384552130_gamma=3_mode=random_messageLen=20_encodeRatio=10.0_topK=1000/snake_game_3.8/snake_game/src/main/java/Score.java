/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;
    
    /** Points awarded for each food consumed */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Default constructor for Score class.
     * Initializes the score to its default value.
     */
    public Score() {
        this.currentScore = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Adds points to the current score.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to its initial value.
     */
    public void reset() {
        this.currentScore = INITIAL_SCORE;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
}