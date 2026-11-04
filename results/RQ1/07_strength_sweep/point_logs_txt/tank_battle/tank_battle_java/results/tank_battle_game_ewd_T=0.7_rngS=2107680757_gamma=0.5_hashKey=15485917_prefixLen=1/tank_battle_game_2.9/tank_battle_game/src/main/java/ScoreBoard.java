/**
 * ScoreBoard class keeps track of the game score and updates it based on game events.
 * This class implements the pure rule for score management in the tank game.
 */
public class ScoreBoard {
    /** Current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /** 
     * Update the score based on game events such as tank destructions.
     * For this implementation, we'll increase score when an enemy tank is destroyed.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed tanks
        // - Increase score accordingly
        // - Handle other game events that affect score
        
        // For now, we'll just increment the score by a fixed amount
        // as a placeholder for the actual scoring logic
        this.score += 10;
    }
    
    /** 
     * Get the current score
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /** 
     * Set the score to a specific value
     * 
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}