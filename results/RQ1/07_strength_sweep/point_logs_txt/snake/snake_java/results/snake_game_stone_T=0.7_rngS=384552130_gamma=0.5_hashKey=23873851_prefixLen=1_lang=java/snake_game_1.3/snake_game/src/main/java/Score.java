/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score tracking and updating logic.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when food is consumed.
     * Adds points for each food item eaten.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to zero.
     * Called at the beginning of a new game.
     */
    public void reset() {
        this.currentScore = 0;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return this.currentScore;
    }
}