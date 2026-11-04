/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_KILL_POINTS = 100;
    private static final int PLAYER_DAMAGE_PENALTY = 10;

    /**
     * Constructor initializes the score board with zero points.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method currently serves as a placeholder for more complex scoring logic.
     * In a real implementation, this might handle enemy kills, player damage, etc.
     */
    public void updateScore() {
        // Placeholder implementation - in a real game this would contain
        // actual scoring logic based on game events
        // For example: incrementing score when enemies are destroyed
        // or decrementing when player takes damage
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
}