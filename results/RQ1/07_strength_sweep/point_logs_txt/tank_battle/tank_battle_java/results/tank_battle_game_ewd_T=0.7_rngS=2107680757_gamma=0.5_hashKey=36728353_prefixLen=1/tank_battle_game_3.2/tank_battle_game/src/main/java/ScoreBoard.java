/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;

    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on collisions and events.
     * This method is called after collision detection to update the score.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to update
        // the score based on various events like tank destruction, bullet hits, etc.
        // For now, we'll keep it simple and just increment the score for demonstration.
        this.score += 10;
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
     * Sets the score to a specified value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}