/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destruction.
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
     * Currently, this implementation increases score when an enemy tank is destroyed.
     * 
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        
        // Check if any enemy tanks were destroyed
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() <= 0) {
                // Increase score when enemy is destroyed
                score += 100;
            }
        }
        
        // Check if player tank was destroyed
        if (player != null && player.getHealth() <= 0) {
            // Decrease score when player is destroyed
            score -= 50;
        }
        
        // Bonus points for destroying bullets
        // Note: This is a simplified implementation
        // In a real game, we might want to track destroyed bullets separately
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                // Skip null bullets
                continue;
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
}