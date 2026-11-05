/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score */
    private int score;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the scoreboard with default value.
     */
    public ScoreBoard() {
        this(DEFAULT_INITIAL_SCORE);
    }

    /**
     * Constructor for ScoreBoard class with custom initial score.
     *
     * @param initialScore initial score value
     */
    public ScoreBoard(int initialScore) {
        this.score = initialScore;
    }

    /**
     * Updates the score when the bird passes a pipe.
     * Increases the score by 1.
     */
    public void updateScore() {
        score++;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        score = 0;
    }
}