/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score */
    private int score;
    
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
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method increments the score by 1.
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