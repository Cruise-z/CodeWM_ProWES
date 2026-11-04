/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on collisions detected in the game.
     * This method implements the core scoring logic.
     *
     * @param collisions the collisions detected in the game
     */
    public void updateScore(int collisions) {
        // For each collision, increase the score
        this.score += collisions * 100;
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}