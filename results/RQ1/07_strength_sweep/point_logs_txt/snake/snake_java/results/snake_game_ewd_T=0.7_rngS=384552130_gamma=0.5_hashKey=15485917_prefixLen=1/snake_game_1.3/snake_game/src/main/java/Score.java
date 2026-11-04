/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides the current score value.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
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
     * @return the current score value
     */
    public int getScore() {
        return this.currentScore;
    }

    /**
     * Resets the score to the default initial value.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }
}