/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the game score based on game events.
     * This method implements the scoring rules for the tank game.
     */
    public void updateScore() {
        // In a more complex implementation, this would calculate score
        // based on kills, time survived, etc.
        // For now, we'll just increment the score by a fixed amount
        // as an example of how the score could be updated
        
        // Example scoring logic:
        // - Destroying an enemy tank: +100 points
        // - Being hit by enemy: -10 points
        // - Surviving a round: +50 points
        
        // Since we don't have detailed game state tracking in this simplified version,
        // we'll just simulate a basic score increase
        this.score += 1;
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}