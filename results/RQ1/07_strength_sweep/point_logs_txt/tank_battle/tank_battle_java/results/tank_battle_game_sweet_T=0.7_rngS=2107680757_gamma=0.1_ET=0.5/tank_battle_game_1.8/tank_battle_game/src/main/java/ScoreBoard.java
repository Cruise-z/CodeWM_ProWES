/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score of the game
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
     * This method implements the scoring logic for the game.
     * In a real implementation, this might be called when bullets hit tanks,
     * or when enemies are destroyed.
     */
    public void updateScore() {
        // In a simplified implementation, we'll just increment the score
        // In a real game, this would be more complex and based on game events
        score += 10; // Add 10 points for each update (this is just an example)
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}