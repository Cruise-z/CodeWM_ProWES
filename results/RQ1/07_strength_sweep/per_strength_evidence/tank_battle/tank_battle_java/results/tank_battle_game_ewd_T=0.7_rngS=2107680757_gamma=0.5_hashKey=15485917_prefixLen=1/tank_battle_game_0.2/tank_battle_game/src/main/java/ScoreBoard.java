/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a simplified implementation, increases score when enemies are destroyed.
     */
    public void updateScore() {
        // In a more complex game, this method would check for various events
        // and update the score accordingly. For now, we'll just increment
        // the score when enemies are destroyed (this is a placeholder).
        // A real implementation might check the state of enemies and update
        // score based on how many were destroyed.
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
     * Increases the score by the specified amount.
     *
     * @param points the points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}