/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    /** Current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /** 
     * Update the game score based on events like hits or kills.
     * This method is called during game updates to adjust the score.
     */
    public void updateScore() {
        // In a more complete implementation, this would contain logic
        // to update score based on game events like enemy kills, player hits, etc.
        // For now, we'll just keep the score as is, but the method is available
        // for future expansion.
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
    
    /** 
     * Add points to the current score
     * 
     * @param points points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}