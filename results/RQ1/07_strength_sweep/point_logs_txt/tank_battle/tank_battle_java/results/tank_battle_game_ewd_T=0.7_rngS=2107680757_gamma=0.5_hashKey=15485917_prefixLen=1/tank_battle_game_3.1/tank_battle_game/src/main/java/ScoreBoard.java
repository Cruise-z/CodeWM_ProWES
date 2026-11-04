/**
 * ScoreBoard class keeps track of the game score and updates it based on game events.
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
     * Update the score based on game events such as tank destructions
     * In a more complete implementation, this would handle various scoring scenarios
     */
    public void updateScore() {
        // In a simple implementation, we don't modify the score in this method
        // In a more complete implementation, this would:
        // - Increase score when enemy tanks are destroyed
        // - Decrease score when player tank is destroyed
        // - Handle other game events that affect score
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
     * Set the score to a specific value
     * 
     * @param score New score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /** 
     * Add points to the current score
     * 
     * @param points Points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}