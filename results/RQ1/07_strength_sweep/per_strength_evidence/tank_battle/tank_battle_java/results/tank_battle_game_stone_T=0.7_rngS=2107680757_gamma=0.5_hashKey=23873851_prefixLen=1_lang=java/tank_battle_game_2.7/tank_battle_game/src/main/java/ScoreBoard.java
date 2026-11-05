/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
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
     * For example, when a tank is hit or destroyed.
     */
    public void updateScore() {
        // In a more complex implementation, this method would update the score
        // based on various game events like tank destruction, hits, etc.
        // For now, we'll just increment the score for demonstration purposes
        this.score += 10;
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}