/**
 * ScoreBoard class keeps track of the game score.
 * This class implements scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor initializes the score board with default score.
     */
    public ScoreBoard() {
        this(DEFAULT_SCORE);
    }

    /**
     * Constructor initializes the score board with specified score.
     * 
     * @param score the initial score value
     */
    public ScoreBoard(int score) {
        this.score = score;
    }

    /**
     * Updates the game score based on game events.
     * This method can be extended to handle different scoring scenarios.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a real implementation, this might increase score based on hits, kills, etc.
        this.score += 1;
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
     * Sets the score.
     * 
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}