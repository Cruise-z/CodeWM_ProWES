/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score during gameplay.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** Default constructor for the Score class */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In this implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }
    
    /**
     * Resets the score to zero.
     * Called when the game is restarted or initialized.
     */
    public void reset() {
        this.currentScore = 0;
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