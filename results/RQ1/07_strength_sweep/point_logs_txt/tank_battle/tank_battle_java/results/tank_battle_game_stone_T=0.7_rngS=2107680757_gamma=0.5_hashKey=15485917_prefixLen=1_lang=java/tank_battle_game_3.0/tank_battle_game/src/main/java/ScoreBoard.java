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
     * Updates the game score based on events like hits or kills.
     * This method can be extended to handle different scoring scenarios.
     */
    public void updateScore() {
        // In a more complex implementation, this would calculate score
        // based on hits, kills, time, etc.
        // For now, we'll just increment the score for demonstration purposes
        this.score += 10;
    }
    
    /** 
     * Gets the current score
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /** 
     * Sets the score to a specific value
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}