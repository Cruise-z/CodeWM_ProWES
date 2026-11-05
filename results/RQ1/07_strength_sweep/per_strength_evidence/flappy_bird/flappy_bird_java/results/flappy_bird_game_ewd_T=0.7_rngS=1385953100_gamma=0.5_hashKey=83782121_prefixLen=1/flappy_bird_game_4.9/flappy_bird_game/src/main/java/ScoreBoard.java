/**
 * Manages the score tracking for the Flappy Bird game.
 * This class implements pure rule logic for updating and retrieving the score.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when a pipe is successfully passed.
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