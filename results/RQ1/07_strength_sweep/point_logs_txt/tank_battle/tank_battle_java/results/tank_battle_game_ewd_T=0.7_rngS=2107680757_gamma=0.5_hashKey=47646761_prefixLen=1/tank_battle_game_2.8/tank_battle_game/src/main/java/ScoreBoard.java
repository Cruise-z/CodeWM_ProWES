/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    
    /** Current score of the game */
    private int score;
    
    /** Default constructor for ScoreBoard class */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be triggered by various game events
     * such as destroying enemies or collecting power-ups.
     */
    public void updateScore() {
        // Simple score increment - in a real implementation this would be more complex
        // and based on actual game events
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}