/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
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
     * Update the game score based on game events.
     * This method implements the core scoring logic for the tank game.
     * Currently, it increments the score by 10 points for each update.
     * In a more complex game, this could be based on kills, time, etc.
     */
    public void updateScore() {
        // Increment score by 10 points for each update
        this.score += 10;
    }
    
    /**
     * Get the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
}