/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Current score */
    private int score;
    
    /** Score increment when passing a pipe */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe The pipe that was passed
     */
    public void updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            score += SCORE_INCREMENT;
            pipe.setPassed();
        }
    }

    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
}