/**
 * Score class implements the scoring rules for the Snake game.
 * This class handles score updates and provides access to the current score.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The points awarded for eating food */
    private static final int FOOD_POINTS = 10;

    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score by the specified amount.
     * This method is called when the snake consumes food.
     *
     * @param points the points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }

    /**
     * Gets the current score.
     *
     * @return the current score as an integer
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
    
    /**
     * Resets the score to zero.
     * This method is typically called when starting a new game.
     */
    public void reset() {
        this.currentScore = 0;
    }
}