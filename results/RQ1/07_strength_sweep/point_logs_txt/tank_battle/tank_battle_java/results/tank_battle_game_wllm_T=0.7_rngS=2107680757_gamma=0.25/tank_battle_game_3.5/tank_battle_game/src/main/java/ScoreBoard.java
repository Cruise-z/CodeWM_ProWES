/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor initializes the score board with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method can be extended to handle different scoring rules.
     */
    public void updateScore() {
        // Placeholder for future scoring logic
        // Currently does nothing, but can be extended
    }

    /**
     * Adds points to the current score.
     *
     * @param points Points to add to the score
     */
    public void addScore(int points) {
        this.score += points;
    }

    /**
     * Gets the current score.
     *
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }
}