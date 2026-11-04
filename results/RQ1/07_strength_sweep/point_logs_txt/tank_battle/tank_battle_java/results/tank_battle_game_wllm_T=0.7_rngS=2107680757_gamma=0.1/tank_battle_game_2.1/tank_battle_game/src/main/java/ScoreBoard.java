/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method implements the scoring rules for the tank game.
     * For example, award points for destroying enemies.
     */
    public void updateScore() {
        // Simple scoring logic: award points for each destroyed enemy
        // In a more complex implementation, this would check game state
        // and update score based on various events
        score += 10; // Award 10 points for each update (example)
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     * This method can be used to start a new game or reset scores.
     */
    public void resetScore() {
        this.score = 0;
    }
}