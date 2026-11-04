/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a full implementation, this method would be called when
     * enemies are destroyed or other scoring events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real game, this would be triggered by specific events like enemy destruction
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}