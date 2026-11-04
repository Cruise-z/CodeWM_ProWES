/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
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
     * In a real implementation, this might be triggered by collisions or other game events.
     */
    public void updateScore() {
        // For now, we'll just increment the score slightly
        // In a more complex game, this could be based on kills, time, etc.
        score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return score;
    }
}