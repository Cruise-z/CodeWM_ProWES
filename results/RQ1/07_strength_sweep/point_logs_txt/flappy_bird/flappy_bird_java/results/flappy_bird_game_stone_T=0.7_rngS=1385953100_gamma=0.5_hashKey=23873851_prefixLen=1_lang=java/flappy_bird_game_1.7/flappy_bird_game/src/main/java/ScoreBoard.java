/**
 * Manages the score in the Flappy Bird game.
 * Implements pure scoring logic without any UI or environment dependencies.
 */
public class ScoreBoard {
    /** Current score of the game */
    private int score;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * This method should be called when the bird successfully navigates through a pipe.
     */
    public void updateScore() {
        score++;
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Resets the score to zero.
     * This method can be used to restart the game.
     */
    public void resetScore() {
        this.score = 0;
    }
}