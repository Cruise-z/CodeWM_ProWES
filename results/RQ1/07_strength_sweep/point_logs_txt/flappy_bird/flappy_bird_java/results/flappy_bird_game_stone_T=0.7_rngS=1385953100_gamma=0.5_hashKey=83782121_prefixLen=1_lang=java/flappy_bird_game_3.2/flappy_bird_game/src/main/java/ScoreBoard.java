/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring logic without any side effects.
 */
public class ScoreBoard {
    /** The current score of the game. */
    private int score;
    
    /** The increment value for each pipe passed. */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * 
     * @param pipes list of pipes that have been passed
     * @return the updated score
     */
    public int updateScore(java.util.List<Pipe> pipes) {
        // For each pipe that has been passed, increment the score
        for (Pipe pipe : pipes) {
            // In a real implementation, we would track which pipes have been passed
            // For now, we'll just increment the score by a fixed amount
            score += PIPE_PASS_INCREMENT;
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