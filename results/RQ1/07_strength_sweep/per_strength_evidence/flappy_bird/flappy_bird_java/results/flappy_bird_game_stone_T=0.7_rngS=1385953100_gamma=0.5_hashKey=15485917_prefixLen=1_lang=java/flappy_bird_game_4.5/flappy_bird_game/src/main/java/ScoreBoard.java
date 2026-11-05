/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The increment applied to the score when passing through a pipe */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Constructs a new ScoreBoard object with an initial score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called whenever the bird successfully passes through a pipe.
     */
    public void updateScore() {
        score += SCORE_INCREMENT;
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