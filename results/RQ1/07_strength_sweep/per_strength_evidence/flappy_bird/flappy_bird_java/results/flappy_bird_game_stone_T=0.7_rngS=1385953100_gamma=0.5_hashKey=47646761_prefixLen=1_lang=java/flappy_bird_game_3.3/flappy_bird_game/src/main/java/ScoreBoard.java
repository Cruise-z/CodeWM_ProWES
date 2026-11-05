/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without side effects.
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
     * @param initialScore Initial score value
     */
    public ScoreBoard(int initialScore) {
        this.score = initialScore;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * Increments the score by 1.
     *
     * @return Updated score
     */
    public int updateScore() {
        score++;
        return score;
    }
    
    /**
     * Gets the current score.
     *
     * @return Current score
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