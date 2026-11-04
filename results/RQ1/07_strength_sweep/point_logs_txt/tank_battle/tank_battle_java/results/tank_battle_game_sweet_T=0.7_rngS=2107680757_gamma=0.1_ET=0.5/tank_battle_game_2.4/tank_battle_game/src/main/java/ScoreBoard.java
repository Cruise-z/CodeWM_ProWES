/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method is called after collisions are detected to update the score.
     */
    public void updateScore() {
        // In a more complex implementation, this method would process
        // collision events and update score accordingly
        // For now, we'll just simulate score updates
        
        // Example: Add points for each enemy killed
        // This would typically be called with actual collision data
        // For demo purposes, we'll just increment score
        this.score += 10;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }

    /**
     * Adds points to the current score.
     * 
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Subtracts points from the current score.
     * 
     * @param points the points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
        // Ensure score doesn't go below zero
        if (this.score < 0) {
            this.score = 0;
        }
    }
}