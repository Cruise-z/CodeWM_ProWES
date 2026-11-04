/**
 * Manages the score in the Flappy Bird game.
 * Implements pure rule logic for score updates.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
    }
    
    /**
     * Updates the score.
     * Increases the score by one point.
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
        this.score = DEFAULT_INITIAL_SCORE;
    }
}