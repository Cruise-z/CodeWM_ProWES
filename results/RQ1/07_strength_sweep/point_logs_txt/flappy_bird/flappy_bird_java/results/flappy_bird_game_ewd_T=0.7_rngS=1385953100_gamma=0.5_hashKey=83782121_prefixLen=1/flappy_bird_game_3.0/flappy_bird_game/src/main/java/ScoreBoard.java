/**
 * Manages the score tracking in the Flappy Bird game.
 * Implements pure scoring rules without side effects.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The increment value for each pipe passed */
    private static final int PIPE_PASS_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard with initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when a pipe is successfully passed.
     * 
     * @param pipesPassed the number of pipes passed since last update
     */
    public void updateScore(int pipesPassed) {
        this.score += pipesPassed * PIPE_PASS_INCREMENT;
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