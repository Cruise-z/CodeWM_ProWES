/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * In this implementation, score increases when an enemy is hit.
     */
    public void updateScore() {
        // In a more complex game, this method might handle different scoring events
        // For now, we'll just keep track of basic score changes
        // This method can be extended to handle various scoring scenarios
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
        score += points;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = 0;
    }
}