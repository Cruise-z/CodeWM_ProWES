/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method implements the scoring rules of the game.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic
        // to update score based on collisions, kills, etc.
        // For now, we'll just increment the score for demonstration purposes.
        score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}