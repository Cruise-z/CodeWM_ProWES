/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating and managing the score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method implements the core scoring logic.
     * 
     * @param eventType Type of event that affects the score
     * @param points Points to add or subtract from the score
     */
    public void updateScore(String eventType, int points) {
        // Apply score changes based on event type
        switch (eventType) {
            case "enemy_killed":
                this.score += points;
                break;
            case "player_hit":
                this.score += points;
                break;
            default:
                // For other events, just update the score directly
                this.score += points;
                break;
        }
    }

    /**
     * Updates the score based on game events without specifying the exact event type.
     * This method handles the standard scoring logic for the tank game.
     * 
     * @param points Points to add or subtract from the score
     */
    public void updateScore(int points) {
        this.score += points;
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