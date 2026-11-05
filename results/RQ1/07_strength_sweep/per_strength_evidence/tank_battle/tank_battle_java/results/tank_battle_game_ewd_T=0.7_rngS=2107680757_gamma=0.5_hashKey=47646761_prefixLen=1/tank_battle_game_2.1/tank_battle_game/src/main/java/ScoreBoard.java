/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic according to the game rules.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when events like enemy destruction occur.
     */
    public void updateScore() {
        // For this basic implementation, we'll increment the score
        // In a more complex game, this would be triggered by specific events
        this.score++;
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
}