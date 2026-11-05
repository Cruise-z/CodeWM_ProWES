/**
 * ScoreBoard class keeps track of the game score.
 * This class implements pure rules for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method currently just increments the score, but can be extended
     * to handle different scoring rules.
     */
    public void updateScore() {
        // In a more complex game, this might check for various events
        // For now, we'll just keep the score as is since scoring happens elsewhere
    }

    /**
     * Adds points to the current score.
     *
     * @param points the points to add to the score
     */
    public void addScore(int points) {
        this.score += points;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}