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
     * Default constructor that initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method can be extended to handle different scoring scenarios.
     */
    public void updateScore() {
        // In a more complex game, this could handle various scoring events
        // For now, we'll keep it simple and just ensure the score is updated
        // when needed
    }

    /**
     * Adds points to the current score.
     * 
     * @param points amount of points to add
     */
    public void addScore(int points) {
        if (points > 0) {
            this.score += points;
        }
    }

    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}