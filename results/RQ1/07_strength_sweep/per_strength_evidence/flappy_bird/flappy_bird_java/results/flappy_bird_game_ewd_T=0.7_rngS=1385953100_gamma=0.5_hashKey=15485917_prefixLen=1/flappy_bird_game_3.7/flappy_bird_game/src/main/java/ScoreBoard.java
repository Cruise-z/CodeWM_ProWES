/**
 * Manages the score in the Flappy Bird game.
 * This class implements pure rules for updating and retrieving the score.
 */
public class ScoreBoard {
    /** The current score of the game. */
    private int score;
    
    /** The increment applied to the score when passing through a pipe. */
    private static final int SCORE_INCREMENT = 1;

    /**
     * Creates a new ScoreBoard instance with an initial score of zero.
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
     * @return The current score of the game.
     */
    public int getScore() {
        return score;
    }
}