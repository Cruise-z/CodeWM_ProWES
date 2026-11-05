/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    // Score constants
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_DESTROYED_POINTS = 50;

    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In a more complex implementation, this would consider various game events.
     * For now, it demonstrates the basic scoring mechanism.
     */
    public void updateScore() {
        // In a real implementation, this method would evaluate game events
        // and update the score accordingly based on collisions, kills, etc.
        // For simplicity, we'll just increment the score for demonstration
        // purposes, though in a full implementation this would be more complex
        this.score += 1;
    }

    /**
     * Gets the current score.
     *
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Adds points to the current score.
     *
     * @param points Points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}