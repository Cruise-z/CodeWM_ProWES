/**
 * ScoreBoard class manages the scoring logic for the Flappy Bird game.
 * It keeps track of the current score and updates it when the bird passes through pipes.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The default initial score */
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor to initialize the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called when the bird successfully passes through a pipe.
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