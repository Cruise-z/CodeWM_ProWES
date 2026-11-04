/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as enemy destruction and player damage.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_DAMAGE_PENALTY = 10;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method currently serves as a placeholder for more complex scoring logic.
     * In a real implementation, it would handle various scoring scenarios.
     */
    public void updateScore() {
        // Placeholder for future scoring logic
        // For now, we'll just ensure the score remains valid
        this.score = Math.max(0, this.score);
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
        this.score = Math.max(0, this.score - points);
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}