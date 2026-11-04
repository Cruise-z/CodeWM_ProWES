/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score during gameplay.
 */
public class Score {
    /** The current score of the player */
    private int score;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Adds points per food to the current score.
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
        return score;
    }
}