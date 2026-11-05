/**
 * Score represents the scoring system in the game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    // Current score of the player
    private int currentScore;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In a typical snake game, each food item gives 1 point.
     */
    public void update() {
        this.currentScore++;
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