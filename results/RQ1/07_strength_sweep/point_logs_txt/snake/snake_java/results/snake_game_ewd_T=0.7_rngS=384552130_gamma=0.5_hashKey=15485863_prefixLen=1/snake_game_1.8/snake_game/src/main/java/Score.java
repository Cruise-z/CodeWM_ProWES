/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates when the snake consumes food.
 */
public class Score {
    // Current score of the game
    private int currentScore;
    
    // Default increment value for each food consumption
    private static final int SCORE_INCREMENT = 10;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predefined increment value.
     */
    public void update() {
        this.currentScore += SCORE_INCREMENT;
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return the current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}