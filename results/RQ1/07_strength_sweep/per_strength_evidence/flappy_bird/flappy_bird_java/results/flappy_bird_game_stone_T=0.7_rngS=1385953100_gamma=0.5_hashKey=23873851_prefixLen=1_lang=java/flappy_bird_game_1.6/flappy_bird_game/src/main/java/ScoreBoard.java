/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    /** Points awarded for passing through a pipe */
    private static final int POINTS_PER_PIPE = 1;

    /** Current score of the game */
    private int score;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called when the bird successfully passes a pipe.
     */
    public void updateScore() {
        score += POINTS_PER_PIPE;
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Resets the score to zero.
     * This method is typically called when starting a new game.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}