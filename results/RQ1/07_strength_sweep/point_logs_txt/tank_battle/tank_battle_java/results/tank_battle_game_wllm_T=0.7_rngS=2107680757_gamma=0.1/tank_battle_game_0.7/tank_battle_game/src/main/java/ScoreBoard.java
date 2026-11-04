/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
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
        this.score += points;
    }
    
    /**
     * Updates the game score with a default value of 10 points.
     * This method is used when no specific point value is provided.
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