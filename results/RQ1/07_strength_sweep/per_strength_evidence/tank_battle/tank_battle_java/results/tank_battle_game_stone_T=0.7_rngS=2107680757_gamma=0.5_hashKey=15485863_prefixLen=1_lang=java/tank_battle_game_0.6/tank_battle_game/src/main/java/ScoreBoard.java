/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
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
     * Updates the game score based on game events.
     * In a real implementation, this might be called when tanks are hit or destroyed.
     */
    public void updateScore() {
        // In a more complex game, this would contain logic to update score
        // based on various game events like tank destruction, time bonuses, etc.
        // For now, we'll just keep the score as is, but this method exists
        // to demonstrate the concept of score management.
    }
    
    /**
     * Gets the current game score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the game score to a specific value.
     * 
     * @param score New score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points Points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}