/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Constants
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on events (e.g., destroying enemies).
     * In a simple implementation, this just increments the score.
     */
    public void updateScore() {
        // In a more complex game, this might calculate score based on various factors
        // For now, we'll leave it as a placeholder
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
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
}