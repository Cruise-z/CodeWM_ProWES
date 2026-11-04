/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * For example, when a tank is destroyed or bullet hits a target.
     */
    public void updateScore() {
        // In a real implementation, this would contain logic to update score
        // based on game events like destroying enemies, hitting targets, etc.
        // For now, we'll just increment the score by a fixed amount as an example
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}