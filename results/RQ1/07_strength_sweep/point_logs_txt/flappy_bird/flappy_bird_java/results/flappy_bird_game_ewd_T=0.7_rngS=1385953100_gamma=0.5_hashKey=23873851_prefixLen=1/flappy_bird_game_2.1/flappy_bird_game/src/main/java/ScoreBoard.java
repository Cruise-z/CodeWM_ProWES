/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the scoreboard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
    }

    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe The pipe that was passed
     * @return The updated score
     */
    public int updateScore(Pipe pipe) {
        // Only increment score if the pipe hasn't been passed yet
        if (!pipe.isPassed()) {
            score++;
            pipe.setPassed(true);
        }
        return score;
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
        score = DEFAULT_INITIAL_SCORE;
    }
}