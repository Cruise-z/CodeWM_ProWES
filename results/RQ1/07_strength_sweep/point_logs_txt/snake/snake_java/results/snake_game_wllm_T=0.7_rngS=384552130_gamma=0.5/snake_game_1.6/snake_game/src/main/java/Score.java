/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating and managing the player's score.
 */
public class Score {
    // Current score of the player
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
     * @param points The points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}