/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores in the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This method implements the scoring logic for the tank game.
     * For example, when an enemy is hit, the score increases.
     */
    public void updateScore() {
        // Simple scoring logic - increase score by 10 points for each hit
        // In a more complex game, this could be based on various factors
        this.score += 10;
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
        this.score = 0;
    }
}