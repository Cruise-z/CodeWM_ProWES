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
     * Constructs a new ScoreBoard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @return the updated score
     */
    public int updateScore() {
        score += POINTS_PER_PIPE;
        return score;
    }

    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}