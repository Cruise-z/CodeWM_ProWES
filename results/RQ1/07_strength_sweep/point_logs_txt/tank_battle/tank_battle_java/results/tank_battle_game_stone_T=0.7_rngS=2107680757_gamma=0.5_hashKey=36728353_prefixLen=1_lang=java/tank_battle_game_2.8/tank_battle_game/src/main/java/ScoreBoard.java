/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and events.
     * This method implements the core scoring rules for the tank game.
     */
    public void updateScore() {
        // For now, we simply increment the score
        // In a more complex game, this would contain logic based on collisions,
        // destroyed enemies, etc.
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
        this.score = 0;
    }
}