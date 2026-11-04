/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor for ScoreBoard.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * For example, when a tank is hit or destroyed.
     */
    public void updateScore() {
        // In a more complex implementation, this method would
        // calculate score based on various game events
        // For now, we'll just increment the score for demonstration
        // In a real game, this could be based on hits, kills, time survived, etc.
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}