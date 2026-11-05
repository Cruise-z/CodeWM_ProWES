/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring updates.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when collisions occur
     * or other scoring events happen.
     */
    public void updateScore() {
        // In this simple implementation, we don't change the score
        // In a more complex game, this might increment score for kills, etc.
        // For now, we'll just keep the score as is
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
     * Sets the score to a new value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increments the score by a specified amount.
     *
     * @param points the points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}