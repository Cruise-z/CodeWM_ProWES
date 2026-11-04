/**
 * Score class handles scoring rules for the Snake game.
 * This class tracks and updates the player's score during gameplay.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The score increment applied when food is consumed */
    private static final int SCORE_INCREMENT = 10;

    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score by adding the specified points.
     * This method is called when the snake consumes food.
     *
     * @param points the points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }

    /**
     * Gets the current score.
     *
     * @return the current score as an integer
     */
    public int getCurrentScore() {
        return currentScore;
    }

    /**
     * Resets the score to zero.
     * This method is called when starting a new game session.
     */
    public void reset() {
        this.currentScore = 0;
    }
}