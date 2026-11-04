/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The score increment for each food item consumed */
    private static final int SCORE_INCREMENT = 10;

    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predefined increment.
     */
    public void update() {
        this.currentScore += SCORE_INCREMENT;
    }

    /**
     * Resets the score to zero.
     * Called when the game is restarted or reset.
     */
    public void reset() {
        this.currentScore = 0;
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