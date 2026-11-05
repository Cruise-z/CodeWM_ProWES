/**
 * Score represents the scoring system in the game.
 * It handles updating and maintaining the current score.
 */
public class Score {
    // Current score value
    private int currentScore;

    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score by incrementing it by one.
     */
    public void update() {
        this.currentScore++;
    }

    /**
     * Returns the current score.
     *
     * @return The current score value
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}