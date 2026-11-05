/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int INITIAL_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructor to initialize the scoreboard with default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * Increments the score by 1.
     */
    public void updateScore() {
        this.score++;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}