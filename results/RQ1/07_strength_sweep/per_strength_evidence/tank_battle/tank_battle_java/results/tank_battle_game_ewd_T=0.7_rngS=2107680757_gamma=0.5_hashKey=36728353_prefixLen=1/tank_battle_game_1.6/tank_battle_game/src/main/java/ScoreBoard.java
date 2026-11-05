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
     * This method is called after collision detection to update the score.
     * 
     * @param game the Game instance containing all game entities
     */
    public void updateScore(Game game) {
        // In a real implementation, this would check for specific game events
        // such as enemy destruction, player damage, etc.
        // For now, we'll just increment score for demonstration purposes
        this.score += 10;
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