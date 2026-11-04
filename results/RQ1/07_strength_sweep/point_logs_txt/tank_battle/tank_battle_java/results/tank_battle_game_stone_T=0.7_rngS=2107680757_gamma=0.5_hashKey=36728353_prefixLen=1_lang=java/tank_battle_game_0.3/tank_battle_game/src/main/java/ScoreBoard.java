/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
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
     * Updates the game score by adding the specified points.
     * 
     * @param points the points to add to the score (can be negative)
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Updates the game score by adding 10 points (default reward).
     * This method is called when an enemy tank is hit.
     */
    public void updateScore() {
        this.score += 10;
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