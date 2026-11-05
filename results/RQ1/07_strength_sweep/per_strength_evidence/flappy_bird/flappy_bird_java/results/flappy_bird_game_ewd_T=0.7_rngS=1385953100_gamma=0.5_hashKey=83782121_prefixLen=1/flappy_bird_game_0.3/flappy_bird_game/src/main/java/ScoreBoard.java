/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /** The increment value for each passed pipe */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Creates a new scoreboard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when a pipe is passed.
     * 
     * @param pipe the pipe that was passed
     */
    public void updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            score += SCORE_INCREMENT;
            pipe.markAsPassed();
        }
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