/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Game score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score.
     * This method adds the specified points to the current score.
     * 
     * @param points The points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Updates the game score with default points.
     * This method adds 10 points to the current score.
     */
    public void updateScore() {
        this.updateScore(10);
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}