/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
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
     * Update the game score based on game events.
     * This method implements the scoring rules of the game.
     * For example, award points for destroying enemies.
     */
    public void updateScore() {
        // In a more complex implementation, this method would check
        // for various game events and update the score accordingly
        // For now, we'll leave it as a placeholder
        // Example: score += 100 for each enemy destroyed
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
     * Set the score to a specific value.
     * 
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
}