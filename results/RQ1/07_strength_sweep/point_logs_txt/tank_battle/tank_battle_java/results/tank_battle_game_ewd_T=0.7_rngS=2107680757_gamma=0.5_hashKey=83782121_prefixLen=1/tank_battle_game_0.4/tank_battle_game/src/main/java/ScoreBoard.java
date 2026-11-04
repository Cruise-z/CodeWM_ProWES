/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating and managing game scores.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In this simple implementation, score increases when enemies are hit.
     * This method can be extended to handle different scoring rules.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic
        // to update score based on various game events
        // For now, we'll just ensure the score remains consistent
        // with the current game state
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     *
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increases the score by a specified amount.
     *
     * @param points the points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}