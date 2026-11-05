/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int INITIAL_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructor to initialize the scoreboard with default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe The pipe that was passed
     * @return The updated score
     */
    public int updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            score++;
            pipe.setPassed(true);
        }
        return score;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = INITIAL_SCORE;
    }
}