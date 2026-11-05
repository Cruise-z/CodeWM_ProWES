/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores in the tank game.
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
     * Updates the score based on game events.
     * This method implements the core scoring logic for the tank game.
     * For now, it's a placeholder that could be expanded to handle different scoring rules.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex implementation, this could check for kills, destroyed enemies, etc.
    }

    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Sets the score to a new value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}