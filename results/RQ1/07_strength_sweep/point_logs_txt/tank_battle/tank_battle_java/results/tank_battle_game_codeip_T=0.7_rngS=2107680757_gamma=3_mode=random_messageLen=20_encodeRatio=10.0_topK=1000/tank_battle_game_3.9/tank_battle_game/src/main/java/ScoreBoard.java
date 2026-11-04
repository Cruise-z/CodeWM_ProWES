/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score.
     * This method is called during each game update cycle to potentially modify the score.
     * For now, it's a placeholder that could be extended to implement scoring rules.
     */
    public void updateScore() {
        // Placeholder for scoring logic
        // In a more complex implementation, this might:
        // - Increase score when enemies are destroyed
        // - Decrease score for player damage
        // - Add bonuses for special actions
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
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}