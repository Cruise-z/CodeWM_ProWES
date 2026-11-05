/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this would be called after collision detection.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex implementation, this might check for killed enemies
        // or player hits and adjust the score accordingly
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
        return score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}