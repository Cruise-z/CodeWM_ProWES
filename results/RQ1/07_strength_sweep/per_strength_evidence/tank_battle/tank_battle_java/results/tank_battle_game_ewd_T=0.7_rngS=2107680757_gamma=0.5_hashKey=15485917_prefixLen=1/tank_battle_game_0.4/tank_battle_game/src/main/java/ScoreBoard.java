/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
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
     * Updates the game score by adding the specified points.
     *
     * @param points the points to add to the current score
     */
    public void updateScore(int points) {
        score += points;
    }
    
    /**
     * Updates the game score with a default value of 10 points.
     * This method is called when a collision occurs without specifying points.
     */
    public void updateScore() {
        updateScore(10);
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}