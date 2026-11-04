/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Update the game score based on game events.
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // Placeholder implementation - in a real game this would 
        // increment score based on kills, time, etc.
        // For now, we'll just keep the score as is
        // In a more complex implementation, this could:
        // - Increase score for each enemy tank destroyed
        // - Decrease score for player tank damage
        // - Add time-based points
    }

    /**
     * Get the current score.
     *
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Set the score to a specific value.
     *
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Add points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Subtract points from the current score.
     *
     * @param points the points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
    }
}