/**
 * ScoreBoard class manages the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score based on successful pipe passes.
 */
public class ScoreBoard {
    
    /** The current score of the player */
    private int score;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;
    
    /** The points awarded for successfully passing a pipe */
    private static final int POINTS_PER_PIPE = 1;

    /**
     * Constructor to initialize the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score when the bird successfully passes a pipe.
     * Increments the score by the predefined points per pipe.
     */
    public void updateScore() {
        score += POINTS_PER_PIPE;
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