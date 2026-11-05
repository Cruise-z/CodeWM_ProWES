/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = INITIAL_SCORE;
    }

    /**
     * Updates the score by adding the specified points.
     * 
     * @param points the points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }

    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }

    /**
     * Resets the score to the initial value.
     */
    public void reset() {
        this.currentScore = INITIAL_SCORE;
    }
}