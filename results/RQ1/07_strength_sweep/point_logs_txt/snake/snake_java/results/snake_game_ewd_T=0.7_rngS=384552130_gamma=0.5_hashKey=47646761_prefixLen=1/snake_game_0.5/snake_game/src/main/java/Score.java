/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when food is consumed.
     * In this simple implementation, each food item gives 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}