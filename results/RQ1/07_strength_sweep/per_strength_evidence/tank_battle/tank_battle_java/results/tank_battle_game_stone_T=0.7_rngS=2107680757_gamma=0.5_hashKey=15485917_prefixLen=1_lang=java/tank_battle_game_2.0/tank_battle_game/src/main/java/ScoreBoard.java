/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with zero points.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Update the score based on game events.
     * This method handles scoring for destroying enemies and taking damage.
     */
    public void updateScore() {
        // In a more complex implementation, this would process game events
        // For now, we'll just keep the score as is since we don't have event processing
        // In a real game, this would be called after detecting collisions or other events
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
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}