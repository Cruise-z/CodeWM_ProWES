/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method contains the pure rule logic for how score changes during gameplay.
     * In a real implementation, this might be called when bullets hit tanks.
     */
    public void updateScore() {
        // Simple scoring logic - in a real game this might be more complex
        // For now, we'll just increment score for demonstration purposes
        score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return current score value
     */
    public int getScore() {
        return score;
    }
}