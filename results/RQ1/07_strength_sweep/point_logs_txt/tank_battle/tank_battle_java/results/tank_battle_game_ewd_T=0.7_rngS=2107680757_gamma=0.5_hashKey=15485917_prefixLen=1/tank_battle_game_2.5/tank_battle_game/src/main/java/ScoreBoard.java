/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * Currently, this method increments the score when an enemy tank is hit.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this might check for various events
        // For now, we'll just increment score for each hit enemy
        // This is a simplified implementation
        
        // Count killed enemies and add to score
        Tank[] enemies = game.getEnemies();
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                this.score += 100; // Award points for each killed enemy
            }
        }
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}