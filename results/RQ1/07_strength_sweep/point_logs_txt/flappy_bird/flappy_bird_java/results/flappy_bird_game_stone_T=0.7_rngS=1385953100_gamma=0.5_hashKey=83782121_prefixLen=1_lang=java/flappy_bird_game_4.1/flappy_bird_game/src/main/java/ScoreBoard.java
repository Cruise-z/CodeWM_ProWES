/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** The current score of the game. */
    private int score;
    
    /** The increment value for each pipe passed. */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard object with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when a pipe is passed.
     *
     * @param pipes the list of pipes
     * @param birdX the x-coordinate of the bird
     */
    public void updateScore(java.util.List<Pipe> pipes, double birdX) {
        for (Pipe pipe : pipes) {
            if (pipe.hasPassedBird(birdX)) {
                score += PIPE_PASS_INCREMENT;
            }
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
        this.score = 0;
    }
}