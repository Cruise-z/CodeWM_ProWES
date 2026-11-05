/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any environment dependencies.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;
    
    /**
     * Creates a new scoreboard instance with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @return The updated score
     */
    public int updateScore() {
        this.score += PIPE_PASS_INCREMENT;
        return this.score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}