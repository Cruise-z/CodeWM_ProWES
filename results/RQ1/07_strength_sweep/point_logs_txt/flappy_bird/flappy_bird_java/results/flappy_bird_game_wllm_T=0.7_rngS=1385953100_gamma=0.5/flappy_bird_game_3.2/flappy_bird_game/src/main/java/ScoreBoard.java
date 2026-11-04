/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;

    /**
     * Constructor initializes the score board with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Update the score when the bird passes through a pipe.
     * This method increments the score by one point.
     */
    public void updateScore() {
        this.score++;
    }

    /**
     * Get the current score.
     *
     * @return The current score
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