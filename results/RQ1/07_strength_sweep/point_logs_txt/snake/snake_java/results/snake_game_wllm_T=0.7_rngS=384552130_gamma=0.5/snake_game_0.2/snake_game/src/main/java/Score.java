/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score during gameplay.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The score increment applied when food is consumed */
    private static final int SCORE_INCREMENT = 10;
    
    /**
     * Default constructor for Score class.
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