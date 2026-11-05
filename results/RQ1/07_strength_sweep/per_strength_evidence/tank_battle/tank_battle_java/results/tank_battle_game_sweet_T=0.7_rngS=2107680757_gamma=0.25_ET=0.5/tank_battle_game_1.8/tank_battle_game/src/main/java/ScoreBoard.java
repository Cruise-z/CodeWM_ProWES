/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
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
     * Updates the game score based on game events.
     * This method implements the core scoring logic.
     */
    public void updateScore() {
        // In a more complex implementation, this would calculate score
        // based on kills, time survived, etc.
        // For now, we'll just increment the score slightly
        // to demonstrate the concept
        this.score += 1;
    }
    
    /**
     * Gets the current game score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}