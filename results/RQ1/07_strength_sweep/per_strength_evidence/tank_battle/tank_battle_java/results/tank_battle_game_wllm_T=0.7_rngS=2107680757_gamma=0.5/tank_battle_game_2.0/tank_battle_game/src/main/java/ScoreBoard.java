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
     */
    public void updateScore() {
        // In a more complex implementation, this could check for various game events
        // and update the score accordingly. For now, we'll just increment a counter
        // to simulate score changes.
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
}