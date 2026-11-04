/**
 * ScoreBoard class handles the scoring logic in the Flappy Bird game.
 * It provides methods to update and retrieve the current score.
 */
public class ScoreBoard {
    /** The current score of the game */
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
     * Updates the score when the bird passes through a pipe.
     * Increments the score by one point.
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
}