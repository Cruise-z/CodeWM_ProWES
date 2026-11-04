/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Adds points per food to the current score.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
}