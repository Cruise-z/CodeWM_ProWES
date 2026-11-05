/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when collisions occur
     * or other scoring events happen.
     */
    public void updateScore() {
        // Simple scoring logic - increment score for each game tick
        // In a more complex game, this might be based on kills, time, etc.
        score++;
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
        score = 0;
    }
}