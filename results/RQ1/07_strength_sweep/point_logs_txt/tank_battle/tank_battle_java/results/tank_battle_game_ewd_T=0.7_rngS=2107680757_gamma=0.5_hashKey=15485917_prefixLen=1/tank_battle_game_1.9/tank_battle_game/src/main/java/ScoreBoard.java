/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score
     * when certain events occur (e.g., destroying an enemy tank).
     *
     * @param game the current game instance containing game state
     */
    public void updateScore(Game game) {
        // In a more complex game, this would check for various events
        // For now, we'll just increment score for each enemy tank destroyed
        // This is a simplified implementation
        
        // Check if any enemy tanks are destroyed (health <= 0)
        Tank[] enemies = game.getEnemies();
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Award points for destroying an enemy
                this.score += 100;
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
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}