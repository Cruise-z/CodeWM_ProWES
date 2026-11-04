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
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Update the game score based on game events.
     * This method can be extended to handle different scoring scenarios.
     */
    public void updateScore() {
        // Placeholder for future scoring logic
        // Currently does nothing, but can be extended for more complex scoring
    }

    /**
     * Add points to the current score.
     * 
     * @param points Points to be added to the score
     */
    public void addScore(int points) {
        this.score += points;
    }

    /**
     * Get the current score.
     * 
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}