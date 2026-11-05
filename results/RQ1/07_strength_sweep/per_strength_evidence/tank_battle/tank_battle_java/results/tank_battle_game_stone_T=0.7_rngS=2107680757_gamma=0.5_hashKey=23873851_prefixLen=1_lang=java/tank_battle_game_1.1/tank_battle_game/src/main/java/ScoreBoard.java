/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when collisions occur
     * or other scoring events happen.
     */
    public void updateScore() {
        // This is a placeholder implementation
        // In a real game, this might increment score when enemies are hit
        // or decrement when player loses health
        // For now, we'll just keep the score as is
        // A more complete implementation might look like:
        // score += pointsForHit;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a new value.
     * 
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}