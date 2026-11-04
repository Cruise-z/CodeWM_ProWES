/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Update the game score based on game events.
     * This method implements the scoring rules for the game.
     * For example, when a tank is hit, points might be awarded.
     */
    public void updateScore() {
        // In a more complex implementation, this method would contain
        // the actual scoring logic based on game events
        // For now, we'll just increment the score as an example
        this.score += 1;
    }

    /**
     * Get the current score.
     *
     * @return current score value
     */
    public int getScore() {
        return score;
    }

    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}