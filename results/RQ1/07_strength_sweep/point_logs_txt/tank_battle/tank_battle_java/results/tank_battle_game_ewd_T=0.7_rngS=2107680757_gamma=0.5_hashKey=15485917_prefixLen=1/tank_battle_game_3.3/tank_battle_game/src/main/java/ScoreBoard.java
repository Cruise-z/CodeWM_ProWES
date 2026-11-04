/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    /** Current score of the game */
    private int score;
    
    /** Default constructor initializes score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /** 
     * Update the score based on game events
     * In a more complete implementation, this would handle different scoring scenarios
     */
    public void updateScore() {
        // Simple scoring logic - increase score for each enemy hit
        // This is a placeholder for more complex scoring rules
        this.score += 10;
    }
    
    /** 
     * Get the current score
     * 
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /** 
     * Reset the score to zero
     */
    public void resetScore() {
        this.score = 0;
    }
}