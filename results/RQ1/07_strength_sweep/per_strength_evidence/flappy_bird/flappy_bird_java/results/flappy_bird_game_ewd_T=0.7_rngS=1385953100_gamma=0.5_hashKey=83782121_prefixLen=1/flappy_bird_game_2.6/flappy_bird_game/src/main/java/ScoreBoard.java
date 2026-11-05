/**
 * Manages the score tracking for the Flappy Bird game.
 * Implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** The default initial score */
    private static final int INITIAL_SCORE = 0;

    /**
     * Creates a new scoreboard with the initial score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score based on game events.
     * 
     * @param points the points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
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
        this.score = INITIAL_SCORE;
    }
}