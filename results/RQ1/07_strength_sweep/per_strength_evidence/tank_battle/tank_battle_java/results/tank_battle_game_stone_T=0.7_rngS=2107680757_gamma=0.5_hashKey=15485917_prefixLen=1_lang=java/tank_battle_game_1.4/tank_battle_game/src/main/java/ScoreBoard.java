/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This method currently increments the score when a tank is destroyed.
     *
     * @param game the game instance containing current game state
     */
    public void updateScore(Game game) {
        // In a real implementation, this method would check for various game events
        // and update the score accordingly. For this simplified version, we'll just
        // increment the score when an enemy tank is destroyed.
        
        // Check if any enemy tanks are destroyed (health <= 0)
        Tank[] enemies = game.getEnemies();
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Increase score when enemy is destroyed
                this.score += 100;
            }
        }
        
        // Also check if player tank is destroyed
        Tank player = game.getPlayer();
        if (player != null && player.getHealth() <= 0) {
            // Decrease score when player is destroyed
            this.score -= 50;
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
}