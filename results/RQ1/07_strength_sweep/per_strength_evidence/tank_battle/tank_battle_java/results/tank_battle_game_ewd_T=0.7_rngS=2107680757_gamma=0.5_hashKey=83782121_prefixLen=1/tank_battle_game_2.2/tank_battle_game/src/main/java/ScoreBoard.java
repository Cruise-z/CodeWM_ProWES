/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule logic for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILL = 100;
    private static final int POINTS_PER_BULLET_HIT = 10;

    /**
     * Constructor initializes the score board with zero points.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on recent events.
     * In this implementation, it demonstrates basic scoring logic.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex game, this could check for kills, hits, etc.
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