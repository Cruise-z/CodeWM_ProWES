/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and events.
     * This method is called after collision detection to update the score.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Increase score when enemies are hit
        // - Decrease score for player damage
        // - Add bonuses for special actions
        
        // For now, we'll keep the score unchanged as the collision detection
        // logic is simplified and doesn't trigger score changes in this basic version
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the game score to a specified value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}