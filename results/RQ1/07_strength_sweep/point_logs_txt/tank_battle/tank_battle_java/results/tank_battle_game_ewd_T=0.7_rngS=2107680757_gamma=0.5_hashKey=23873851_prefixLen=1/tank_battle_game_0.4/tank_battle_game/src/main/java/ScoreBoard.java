/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method can be extended to handle different types of score updates.
     *
     * @param points the points to add to the current score
     */
    public void updateScore(int points) {
        this.score += points;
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