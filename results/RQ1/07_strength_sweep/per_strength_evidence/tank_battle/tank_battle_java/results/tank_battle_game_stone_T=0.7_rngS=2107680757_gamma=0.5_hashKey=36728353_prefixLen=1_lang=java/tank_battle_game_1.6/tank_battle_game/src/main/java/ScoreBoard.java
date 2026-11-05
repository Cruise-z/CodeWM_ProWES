/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method is called after collision detection to update the score
     * according to the game rules.
     *
     * @param game the Game instance containing all game entities
     */
    public void updateScore(Game game) {
        // In a real implementation, this method would contain logic to
        // calculate and update the score based on game events such as
        // destroying enemies, taking damage, etc.
        // For now, we'll just increment the score for demonstration purposes.
        // In a full implementation, this would be more sophisticated.
        this.score += 10; // Example scoring rule
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}