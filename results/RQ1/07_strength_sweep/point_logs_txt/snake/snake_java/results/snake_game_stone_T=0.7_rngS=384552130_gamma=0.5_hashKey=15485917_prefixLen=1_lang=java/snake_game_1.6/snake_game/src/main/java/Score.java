/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score by adding the specified points.
     *
     * @param points the points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.currentScore = 0;
    }
}