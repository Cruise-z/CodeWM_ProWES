/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update and retrieve the current score.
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
     * Updates the game score based on game events.
     * For example, when a tank is hit or destroyed.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic
        // to update score based on various game events
        // For now, we'll just increment the score for demonstration purposes
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     *
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the game score to a specific value.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}