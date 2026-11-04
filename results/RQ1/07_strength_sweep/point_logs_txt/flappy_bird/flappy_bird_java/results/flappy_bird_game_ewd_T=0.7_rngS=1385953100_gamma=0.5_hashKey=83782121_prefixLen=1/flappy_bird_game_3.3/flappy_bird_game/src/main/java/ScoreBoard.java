/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /** Maximum score achieved */
    private int maxScore;

    /**
     * Constructs a new ScoreBoard with default initial score.
     */
    public ScoreBoard() {
        this(DEFAULT_INITIAL_SCORE);
    }

    /**
     * Constructs a new ScoreBoard with specified initial score.
     *
     * @param initialScore initial score value
     */
    public ScoreBoard(int initialScore) {
        this.score = initialScore;
        this.maxScore = initialScore;
    }

    /**
     * Updates the score when the bird passes a pipe.
     */
    public void updateScore() {
        score++;
        if (score > maxScore) {
            maxScore = score;
        }
    }

    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Gets the maximum score achieved so far.
     *
     * @return maximum score
     */
    public int getMaxScore() {
        return maxScore;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = DEFAULT_INITIAL_SCORE;
    }
}