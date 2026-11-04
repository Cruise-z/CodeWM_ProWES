/**
 * Manages the score tracking for the Flappy Bird game.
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
        this.score = DEFAULT_INITIAL_SCORE;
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
     * Updates the score when the bird passes a pipe.
     * 
     * @return current score after update
     */
    public int updateScore() {
        score++;
        return score;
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
        score = DEFAULT_INITIAL_SCORE;
    }
}