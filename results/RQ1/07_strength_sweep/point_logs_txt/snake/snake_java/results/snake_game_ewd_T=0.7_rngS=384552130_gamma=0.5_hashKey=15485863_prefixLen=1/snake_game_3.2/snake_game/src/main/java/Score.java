/**
 * Score class implements the scoring rules for the Snake game.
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
     * Updates the score by adding the specified points.
     * 
     * @param points the number of points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score value
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}