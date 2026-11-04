/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any dependencies on UI or environment.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment value for each pipe passed. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard object with an initial score of zero.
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
        this.score += SCORE_INCREMENT;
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