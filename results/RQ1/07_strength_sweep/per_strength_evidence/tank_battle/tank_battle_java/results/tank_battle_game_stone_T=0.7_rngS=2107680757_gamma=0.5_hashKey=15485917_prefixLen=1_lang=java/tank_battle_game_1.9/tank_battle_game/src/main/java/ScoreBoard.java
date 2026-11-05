/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the score based on game events.
     * This method implements the core scoring rules for the game.
     * For example, incrementing score when an enemy is hit.
     */
    public void updateScore() {
        // In a more complete implementation, this would check
        // collision results and update score accordingly
        // For now, we'll just keep the score as is
        // In a real game, this might be called after collision detection
        // to award points for hits, kills, etc.
    }
    
    /**
     * Get the current score.
     *
     * @return the current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Set the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increment the score by a specified amount.
     *
     * @param points the points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}