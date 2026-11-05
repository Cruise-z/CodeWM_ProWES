/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method implements the pure rule logic for scoring.
     * 
     * @param eventType The type of event that occurred (e.g., enemy killed, player hit)
     */
    public void updateScore(String eventType) {
        switch (eventType) {
            case "enemy_killed":
                score += POINTS_PER_ENEMY_KILLED;
                break;
            case "player_hit":
                score += POINTS_PER_PLAYER_HIT;
                break;
            default:
                // No score change for unknown events
                break;
        }
    }

    /**
     * Updates the score based on game events without specifying the event type.
     * This method serves as a default update mechanism.
     */
    public void updateScore() {
        // Default implementation - can be extended in future versions
        // For now, no automatic scoring without explicit event type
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}