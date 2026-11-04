/**
 * ScoreBoard class keeps track of the game score.
 * It updates the score based on game events such as tank destructions.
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
     * Currently increments score when an enemy tank is destroyed.
     * 
     * @param points the points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }

    /**
     * Gets the current score of the game.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}