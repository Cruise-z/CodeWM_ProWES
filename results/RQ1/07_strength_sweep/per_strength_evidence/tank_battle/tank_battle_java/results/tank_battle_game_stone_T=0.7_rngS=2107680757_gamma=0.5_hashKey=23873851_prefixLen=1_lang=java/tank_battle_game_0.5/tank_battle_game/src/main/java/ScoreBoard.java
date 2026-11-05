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
     * Updates the score based on game events.
     * This method can be extended to handle different types of score updates.
     */
    public void updateScore() {
        // In a more complex game, this might calculate score based on various factors
        // For now, we'll just keep the current score as is
        // This method exists to fulfill the contract in the design
    }
    
    /**
     * Increases the score by the specified amount.
     *
     * @param points the points to add to the score
     */
    public void increaseScore(int points) {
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
}