/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Default initial score */
    private static final int DEFAULT_INITIAL_SCORE = 0;
    
    /** Current score of the game */
    private int score;
    
    /** Default increment value for each passed pipe */
    private static final int DEFAULT_SCORE_INCREMENT = 1;
    
    /** Amount by which score increases when bird passes a pipe */
    private int scoreIncrement;

    /**
     * Constructor initializes the scoreboard with default values.
     */
    public ScoreBoard() {
        this.score = DEFAULT_INITIAL_SCORE;
        this.scoreIncrement = DEFAULT_SCORE_INCREMENT;
    }

    /**
     * Updates the score when the bird successfully passes a pipe.
     * 
     * @param passedPipe The pipe that was just passed
     */
    public void updateScore(Pipe passedPipe) {
        if (!passedPipe.isPassed()) {
            score += scoreIncrement;
            passedPipe.setPassed();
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
        this.score = DEFAULT_INITIAL_SCORE;
    }
}