/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score during gameplay.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when food is consumed by the snake.
     * Adds points for each food item eaten.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to the default initial value.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score as an integer
     */
    public int getScore() {
        return this.currentScore;
    }
}