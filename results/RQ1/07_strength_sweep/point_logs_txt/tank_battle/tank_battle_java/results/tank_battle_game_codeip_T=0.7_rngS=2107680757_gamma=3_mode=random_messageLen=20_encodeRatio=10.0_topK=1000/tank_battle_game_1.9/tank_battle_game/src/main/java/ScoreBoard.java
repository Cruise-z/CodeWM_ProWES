/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score by adding the specified points.
     *
     * @param points the points to be added to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Updates the game score by a default value of 10 points.
     * This method is called when a tank is hit.
     */
    public void updateScore() {
        this.updateScore(10);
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