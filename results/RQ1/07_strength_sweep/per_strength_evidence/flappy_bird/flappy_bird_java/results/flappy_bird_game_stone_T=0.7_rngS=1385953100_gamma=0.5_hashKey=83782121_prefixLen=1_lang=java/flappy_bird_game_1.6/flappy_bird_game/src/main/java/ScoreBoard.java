/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** The current score of the game. */
    private int score;
    
    /** The increment value added to the score for each pipe passed. */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Creates a new scoreboard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird successfully passes through a pipe.
     * 
     * @param pipes the list of pipes that have been passed
     * @param birdXPosition the x-coordinate of the bird
     */
    public void updateScore(java.util.List<Pipe> pipes, double birdXPosition) {
        for (Pipe pipe : pipes) {
            // Check if the bird has passed this pipe
            if (pipe.getXPosition() + pipe.getPipeWidth() < birdXPosition) {
                score += SCORE_INCREMENT;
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