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
     * Updates the score based on game events.
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // In a more complex game, this could implement different scoring rules
        // For now, we just ensure the score is maintained
    }

    /**
     * Adds points to the current score.
     * 
     * @param points Points to add to the score
     */
    public void addScore(int points) {
        if (points > 0) {
            this.score += points;
        }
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