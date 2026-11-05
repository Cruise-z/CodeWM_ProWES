/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Constructs a new Score instance with default configuration.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Increases the score by the predefined points per food.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score as an integer
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}