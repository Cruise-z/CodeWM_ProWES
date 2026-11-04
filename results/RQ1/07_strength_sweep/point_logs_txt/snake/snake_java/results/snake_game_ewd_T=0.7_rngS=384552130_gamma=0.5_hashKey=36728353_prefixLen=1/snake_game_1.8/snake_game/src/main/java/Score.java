/**
 * Score class implements the scoring rules for the Snake game.
 * It handles the calculation and updating of the player's score.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The default score increment when food is consumed */
    private static final int DEFAULT_SCORE_INCREMENT = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the default increment.
     */
    public void update() {
        this.currentScore += DEFAULT_SCORE_INCREMENT;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
}