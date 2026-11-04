/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Current score of the game */
    private int score;
    
    /** Default increment value for each pipe passed */
    private static final int DEFAULT_SCORE_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes a pipe.
     * 
     * @param pipe the pipe that was passed
     */
    public void updateScore(Pipe pipe) {
        if (!pipe.isPassed()) {
            score += DEFAULT_SCORE_INCREMENT;
            pipe.setPassed(true);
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

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}