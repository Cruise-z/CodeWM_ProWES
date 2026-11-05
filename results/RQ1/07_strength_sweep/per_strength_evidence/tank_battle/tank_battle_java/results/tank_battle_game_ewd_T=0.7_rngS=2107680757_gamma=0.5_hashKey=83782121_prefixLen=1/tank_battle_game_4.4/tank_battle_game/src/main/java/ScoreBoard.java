/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score based on game events.
     * In a more complex game, this might update based on hits, kills, etc.
     */
    public void updateScore() {
        // For this basic implementation, we'll increment the score slightly
        // In a full game, this would be triggered by specific events like killing enemies
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}