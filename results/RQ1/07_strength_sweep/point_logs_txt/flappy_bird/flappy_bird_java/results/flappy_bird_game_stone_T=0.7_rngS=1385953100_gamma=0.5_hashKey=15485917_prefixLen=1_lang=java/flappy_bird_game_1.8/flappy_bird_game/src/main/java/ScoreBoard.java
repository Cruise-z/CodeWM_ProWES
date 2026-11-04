/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    /** The current score of the game. */
    private int score;
    
    /** The increment value for each pipe passed. */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Creates a new ScoreBoard instance with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param pipes list of pipes that the bird has passed
     * @param bird the bird object
     * @return the updated score
     */
    public int updateScore(java.util.List<Pipe> pipes, Bird bird) {
        for (Pipe pipe : pipes) {
            // Check if bird has passed this pipe (bird's x position is greater than pipe's x position + pipe width)
            if (bird.getYPosition() + bird.getWidth() > pipe.getXPosition() + pipe.getWidth()) {
                score += PIPE_PASS_INCREMENT;
            }
        }
        return score;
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