/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In this basic implementation, it increases the score when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to 
        // update score based on various game events like hitting enemies, 
        // collecting power-ups, etc.
        // For now, we'll just increment the score by a fixed amount
        // when called (this could be triggered by collision detection).
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}