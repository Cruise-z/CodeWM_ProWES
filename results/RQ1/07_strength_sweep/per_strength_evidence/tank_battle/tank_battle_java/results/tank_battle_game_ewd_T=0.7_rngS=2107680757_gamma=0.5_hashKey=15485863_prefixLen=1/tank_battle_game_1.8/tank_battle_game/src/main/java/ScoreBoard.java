/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating the score based on game events like tank destructions.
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
     * Updates the score based on game events.
     * In a real implementation, this might be called after detecting collisions
     * or other game events that affect the score.
     */
    public void updateScore() {
        // In this simplified version, we don't actually change the score
        // based on game events since the collision detection already handles
        // health reduction. However, this method exists to allow for future
        // expansion where scoring could be added based on kills, etc.
        // For now, we just ensure the score remains consistent.
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}