/**
 * ScoreBoard class handles the scoring logic for the Flappy Bird game.
 * It tracks and updates the player's score during gameplay.
 */
public class ScoreBoard {
    
    /** The current score of the player */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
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