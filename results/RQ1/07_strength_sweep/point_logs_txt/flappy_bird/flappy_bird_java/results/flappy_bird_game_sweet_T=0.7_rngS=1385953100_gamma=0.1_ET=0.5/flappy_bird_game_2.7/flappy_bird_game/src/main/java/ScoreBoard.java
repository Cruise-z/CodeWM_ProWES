/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    /** Points awarded for passing through a pipe */
    private static final int POINTS_PER_PIPE = 1;
    
    /** Current score */
    private int score;
    
    /**
     * Constructs a new ScoreBoard object with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called when the bird successfully navigates through a pipe.
     */
    public void updateScore() {
        score += POINTS_PER_PIPE;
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
     * This method should be called when starting a new game.
     */
    public void resetScore() {
        score = DEFAULT_SCORE;
    }
}