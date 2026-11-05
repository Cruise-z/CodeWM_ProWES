/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Default constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake eats food.
     * Adds points for each food consumed.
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
        return currentScore;
    }
}