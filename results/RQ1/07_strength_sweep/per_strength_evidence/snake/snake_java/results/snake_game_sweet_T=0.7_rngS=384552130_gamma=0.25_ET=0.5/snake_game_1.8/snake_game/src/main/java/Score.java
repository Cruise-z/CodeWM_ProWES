/**
 * Score class implements the scoring rules for the Snake game.
 * This class handles score updates and provides access to the current score.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for Score class.
     * Initializes the score with a default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when food is consumed by the snake.
     * This method increases the score by a fixed amount for each food item eaten.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
}