/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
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
     * In a real implementation, this method would contain logic to update
     * the score based on tank destructions, hits, etc.
     */
    public void updateScore() {
        // Simplified score update logic
        // In a real game, this might increase score when enemies are hit
        // or decrease when player loses health
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the game score to a specified value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}