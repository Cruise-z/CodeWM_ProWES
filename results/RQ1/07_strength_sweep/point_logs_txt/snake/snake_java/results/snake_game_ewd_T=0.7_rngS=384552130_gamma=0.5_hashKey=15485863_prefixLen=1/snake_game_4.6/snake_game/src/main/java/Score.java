/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score of the player
    private int currentScore;
    
    // Points awarded for each food item consumed
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when food is consumed by the snake.
     * Adds points based on the predefined points per food.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score of the player.
     * 
     * @return the current score as an integer
     */
    public int getCurrentScore() {
        return currentScore;
    }
}