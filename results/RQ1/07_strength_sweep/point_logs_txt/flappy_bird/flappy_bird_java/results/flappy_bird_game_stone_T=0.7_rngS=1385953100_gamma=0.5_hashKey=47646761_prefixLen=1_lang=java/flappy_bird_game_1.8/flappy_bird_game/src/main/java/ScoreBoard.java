/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** The increment value for each passed pipe */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard object with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     */
    public void updateScore() {
        score += SCORE_INCREMENT;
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
        this.score = 0;
    }
}