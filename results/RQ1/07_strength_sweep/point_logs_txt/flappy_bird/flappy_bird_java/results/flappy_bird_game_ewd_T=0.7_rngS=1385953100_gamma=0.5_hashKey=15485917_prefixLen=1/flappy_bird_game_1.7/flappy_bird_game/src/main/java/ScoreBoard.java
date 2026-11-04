/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment applied to the score when passing a pipe. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Creates a new ScoreBoard instance with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * This method should be called when a pipe is successfully passed.
     */
    public void updateScore() {
        this.score += SCORE_INCREMENT;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}