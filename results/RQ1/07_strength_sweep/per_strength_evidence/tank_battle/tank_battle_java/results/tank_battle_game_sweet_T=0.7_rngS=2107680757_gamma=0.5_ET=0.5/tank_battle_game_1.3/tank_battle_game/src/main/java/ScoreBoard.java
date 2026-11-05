/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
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
     * This method currently increments the score for each collision detected.
     * In a more complex game, this could be extended to handle different scoring events.
     */
    public void updateScore() {
        // Increment score for each collision (this is a placeholder implementation)
        // In a real game, this would be called with appropriate parameters
        // to determine how much to increment the score
        this.score += 1;
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the game score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}