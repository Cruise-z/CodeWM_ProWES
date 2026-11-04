/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score.
     * In a real implementation, this might be triggered by various game events
     * such as destroying enemies, avoiding collisions, etc.
     */
    public void updateScore() {
        // Simple implementation: increment score over time
        // In a real game, this would be based on actual game events
        this.score += 1;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the game score to zero.
     * This method can be used to start a new game or reset the score.
     */
    public void resetScore() {
        this.score = 0;
    }
}