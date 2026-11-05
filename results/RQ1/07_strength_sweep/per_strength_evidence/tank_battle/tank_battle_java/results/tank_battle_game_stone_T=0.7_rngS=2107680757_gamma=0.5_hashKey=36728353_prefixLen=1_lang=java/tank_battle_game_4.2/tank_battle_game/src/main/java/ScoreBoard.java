/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this method would contain more complex scoring logic
     * such as points for destroying enemies, time bonuses, etc.
     */
    public void updateScore() {
        // Simplified scoring logic - increment score by 10 for each game cycle
        this.score += 10;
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
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}