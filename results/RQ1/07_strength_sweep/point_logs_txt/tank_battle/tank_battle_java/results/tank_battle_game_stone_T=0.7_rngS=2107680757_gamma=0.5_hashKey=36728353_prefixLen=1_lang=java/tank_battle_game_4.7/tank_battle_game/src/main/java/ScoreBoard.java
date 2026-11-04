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
     * Update the game score.
     * In a real implementation, this method would contain the logic for
     * calculating and updating the score based on game events.
     */
    public void updateScore() {
        // For now, we simply increment the score
        // In a real game, this would be more complex and depend on game events
        this.score += 10;
    }
    
    /**
     * Get the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}