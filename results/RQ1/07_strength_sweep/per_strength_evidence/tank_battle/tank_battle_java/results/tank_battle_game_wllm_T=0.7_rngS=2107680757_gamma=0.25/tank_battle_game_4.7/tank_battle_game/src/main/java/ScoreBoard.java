/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring system for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Update the game score based on game events.
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // In a more complex game, this might include scoring logic based on
        // time, enemies destroyed, etc. For now, we just keep the current score.
    }

    /**
     * Add points to the current score.
     * This method is used when a player destroys an enemy or completes a task.
     *
     * @param points Points to be added to the score
     */
    public void addScore(int points) {
        this.score += points;
    }

    /**
     * Get the current score.
     *
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Reset the score to zero.
     * This method can be used to start a new game or reset scores.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}