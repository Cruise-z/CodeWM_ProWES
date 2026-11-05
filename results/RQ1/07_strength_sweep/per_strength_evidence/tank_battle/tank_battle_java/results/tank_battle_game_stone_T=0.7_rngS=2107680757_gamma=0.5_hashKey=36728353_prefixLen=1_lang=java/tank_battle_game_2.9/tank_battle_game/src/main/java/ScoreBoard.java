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
     * This method is called after collision detection to update the score.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed tanks
        // - Add points for each destruction
        // - Apply penalties for player damage
        // For now, we simply increment the score as a placeholder
        this.score += 1;
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}