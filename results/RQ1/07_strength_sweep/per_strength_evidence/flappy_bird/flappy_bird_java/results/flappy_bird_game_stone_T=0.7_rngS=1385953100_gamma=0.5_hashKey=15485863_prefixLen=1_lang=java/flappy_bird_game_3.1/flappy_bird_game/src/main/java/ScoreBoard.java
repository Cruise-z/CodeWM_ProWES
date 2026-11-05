/**
 * Manages the score in the Flappy Bird game.
 * Implements pure rule logic for updating and tracking the score.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /**
     * Constructor to initialize the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * This method should be called when a pipe is successfully passed.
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
     * This method is typically called when starting a new game.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}