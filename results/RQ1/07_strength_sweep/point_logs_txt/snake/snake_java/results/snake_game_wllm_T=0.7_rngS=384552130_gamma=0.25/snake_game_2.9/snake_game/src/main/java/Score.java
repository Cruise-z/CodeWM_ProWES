/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The score increment for eating food */
    private static final int SCORE_INCREMENT = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Increases the score by the predefined increment.
     */
    public void update() {
        this.currentScore += SCORE_INCREMENT;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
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