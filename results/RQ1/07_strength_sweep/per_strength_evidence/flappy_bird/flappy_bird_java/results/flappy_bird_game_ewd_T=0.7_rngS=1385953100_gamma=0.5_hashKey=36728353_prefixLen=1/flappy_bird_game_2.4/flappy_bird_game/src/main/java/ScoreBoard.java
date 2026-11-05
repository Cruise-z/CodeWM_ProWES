/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score based on successful pipe passes.
 */
public class ScoreBoard {
    /** The current score of the player */
    private int score;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor to initialize the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score when the bird successfully passes through a pipe.
     * Currently, each pipe passed increases the score by 1.
     */
    public void updateScore() {
        score++;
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
     * Resets the score to the initial value.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}