/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating the score when food is consumed by the snake.
 */
public class Score {
    // Current score of the game
    private int currentScore;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when food is consumed by the snake.
     * In this implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.currentScore += 10;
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