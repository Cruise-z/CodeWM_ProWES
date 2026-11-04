/**
 * ScoreBoard class keeps track of the game score and updates it based on game events.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current score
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
     * Updates the score based on game events such as tank destructions.
     * In a more complete implementation, this would consider various game events.
     */
    public void updateScore() {
        // For now, we'll just increment the score slightly to demonstrate scoring
        // In a full implementation, this would be triggered by specific events like:
        // - Destroying an enemy tank
        // - Collecting power-ups
        // - Completing objectives
        score += 1;
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return score;
    }
}