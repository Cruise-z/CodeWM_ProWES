/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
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
     * @param points the points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Updates the game score with a default increment of 10 points.
     */
    public void updateScore() {
        this.updateScore(10);
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}