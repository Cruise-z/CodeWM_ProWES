/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    
    // Current game score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and events.
     * In a real implementation, this would be called after detecting collisions
     * and updating game state.
     */
    public void updateScore() {
        // In a more complex game, this might check for killed enemies,
        // destroyed bullets, or other scoring events
        // For now, we'll just increment the score for demonstration purposes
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