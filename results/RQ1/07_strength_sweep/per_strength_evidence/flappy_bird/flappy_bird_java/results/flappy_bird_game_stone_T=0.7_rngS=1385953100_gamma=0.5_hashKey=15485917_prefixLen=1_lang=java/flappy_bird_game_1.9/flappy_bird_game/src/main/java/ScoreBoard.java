/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    
    /** The current score of the game. */
    private int score;
    
    /** The increment applied to the score when passing a pipe. */
    private static final int SCORE_INCREMENT = 1;
    
    /**
     * Constructs a new ScoreBoard object with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe the pipe that was passed
     * @return the updated score
     */
    public int updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            pipe.setPassed();
            score += SCORE_INCREMENT;
        }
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
        this.score = 0;
    }
}