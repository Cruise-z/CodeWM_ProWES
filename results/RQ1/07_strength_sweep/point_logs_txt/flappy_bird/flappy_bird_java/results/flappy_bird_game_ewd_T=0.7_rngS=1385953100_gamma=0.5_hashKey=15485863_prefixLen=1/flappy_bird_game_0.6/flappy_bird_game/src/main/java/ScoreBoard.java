/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without side effects.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Default score increment when passing a pipe */
    private static final int DEFAULT_SCORE_INCREMENT = 1;
    
    /** Current score */
    private int score;
    
    /** Score increment per pipe passed */
    private int scoreIncrement;
    
    /**
     * Constructs a new ScoreBoard with default settings.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
        this.scoreIncrement = DEFAULT_SCORE_INCREMENT;
    }
    
    /**
     * Constructs a new ScoreBoard with custom settings.
     * 
     * @param initialScore The initial score value
     * @param scoreIncrement The amount to increment score by when passing a pipe
     */
    public ScoreBoard(int initialScore, int scoreIncrement) {
        this.score = initialScore;
        this.scoreIncrement = scoreIncrement;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @return the updated score
     */
    public int updateScore() {
        score += scoreIncrement;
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
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = DEFAULT_INITIAL_SCORE;
    }
}