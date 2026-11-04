/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It implements pure scoring rules without any environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;

    /**
     * Constructor initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called each time the bird successfully passes a pipe.
     */
    public void updateScore() {
        this.score++;
    }

    /**
     * Gets the current score of the game.
     *
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}