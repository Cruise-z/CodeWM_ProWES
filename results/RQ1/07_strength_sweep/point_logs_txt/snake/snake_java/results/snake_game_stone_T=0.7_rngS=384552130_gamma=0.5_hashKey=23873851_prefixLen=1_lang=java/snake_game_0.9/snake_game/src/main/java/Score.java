/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and retrieving the current score.
 */
public class Score {
    private int score;
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Initializes the score to zero.
     */
    public Score() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     */
    public void update() {
        this.score += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}