/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The score increment applied for each food consumed */
    private static final int SCORE_INCREMENT = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predefined increment.
     */
    public void update() {
        this.currentScore += SCORE_INCREMENT;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score as an integer
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.currentScore = 0;
    }
}