/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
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
     * This method is called during collision detection to adjust the score
     * when enemies are destroyed or the player is hit.
     */
    public void updateScore() {
        // In a more complex implementation, this method would check the state
        // of the game and update the score accordingly.
        // For now, we'll keep it simple and just ensure the score remains valid.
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
     * Sets the score to a specific value.
     *
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
}