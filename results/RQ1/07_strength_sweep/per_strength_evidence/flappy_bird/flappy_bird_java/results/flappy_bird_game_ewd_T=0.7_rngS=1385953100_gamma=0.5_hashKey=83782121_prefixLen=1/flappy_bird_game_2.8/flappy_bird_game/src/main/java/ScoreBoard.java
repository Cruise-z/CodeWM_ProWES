/**
 * Manages the score tracking in the Flappy Bird game.
 * Implements pure scoring rules without any side effects.
 */
public class ScoreBoard {
    /** The current score of the player */
    private int score;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;

    /**
     * Creates a new scoreboard with initial score set to zero.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score based on game events.
     * 
     * @param points the points to add to the current score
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
     * Resets the score to the initial value.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}