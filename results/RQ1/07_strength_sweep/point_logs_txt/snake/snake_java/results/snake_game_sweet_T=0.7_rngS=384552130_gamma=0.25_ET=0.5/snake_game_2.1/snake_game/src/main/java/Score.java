/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by one point.
     */
    public void update() {
        this.currentScore += 1;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score as an integer
     */
    public int getScore() {
        return this.currentScore;
    }
}