/**
 * Score class manages the scoring system for the Snake game.
 * It handles updating and resetting the player's score.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The default starting score */
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake consumes food.
     * In this basic implementation, the score increases by 1 point.
     */
    public void update() {
        this.currentScore++;
    }

    /**
     * Resets the score to the default starting value.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Gets the current score.
     *
     * @return the current score as an integer
     */
    public int getScore() {
        return this.currentScore;
    }
}