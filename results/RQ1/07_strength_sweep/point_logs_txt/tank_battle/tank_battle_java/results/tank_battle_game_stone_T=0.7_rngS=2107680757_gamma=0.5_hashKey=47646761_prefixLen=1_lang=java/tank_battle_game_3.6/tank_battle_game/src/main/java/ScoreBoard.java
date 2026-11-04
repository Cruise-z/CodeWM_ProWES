/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be triggered by various game events
     * such as destroying enemies or collecting power-ups.
     */
    public void updateScore() {
        // For now, we'll increment the score by 10 points for each game cycle
        // In a more complex implementation, this would depend on game events
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score The new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}