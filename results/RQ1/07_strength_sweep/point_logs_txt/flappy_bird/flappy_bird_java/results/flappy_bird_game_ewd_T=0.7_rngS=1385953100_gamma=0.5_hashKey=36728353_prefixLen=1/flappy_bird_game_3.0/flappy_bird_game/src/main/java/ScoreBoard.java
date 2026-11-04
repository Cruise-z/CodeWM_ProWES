/**
 * ScoreBoard class manages the scoring logic in the Flappy Bird game.
 * It keeps track of the current score and updates it based on game events.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Constructor to initialize the scoreboard with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * Increments the score by the predefined amount.
     */
    public void updateScore() {
        score += PIPE_PASS_INCREMENT;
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