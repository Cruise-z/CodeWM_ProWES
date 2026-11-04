/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Game score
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
     * This method currently increments the score when called.
     * In a more complex game, this could be based on kills, time, etc.
     */
    public void updateScore() {
        // Simple scoring: increment score by 1 for each update
        score += 1;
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