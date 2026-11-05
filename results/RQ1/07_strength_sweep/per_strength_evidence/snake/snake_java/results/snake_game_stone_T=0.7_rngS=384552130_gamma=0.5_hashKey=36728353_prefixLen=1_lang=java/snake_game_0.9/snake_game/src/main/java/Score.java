/**
 * Score manages the scoring system for the Snake game.
 * It tracks the player's score and provides methods to update it.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The default initial score */
    private static final int INITIAL_SCORE = 0;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to its default value.
     */
    public Score() {
        this.currentScore = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Adds points to the current score based on the game's scoring rules.
     */
    public void update() {
        currentScore += POINTS_PER_FOOD;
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