/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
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
     * This method checks for collisions and updates the score accordingly.
     * 
     * @param game the Game instance containing all entities
     */
    public void updateScore(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check if player has been hit by a bullet
        // Note: This is a simplified check - in a real game, we'd need to track
        // which bullets hit which entities and handle multiple hits
        for (Bullet bullet : bullets) {
            if (isPlayerHit(player, bullet)) {
                // Player was hit - reduce score
                this.score -= 10;
                break;
            }
        }
        
        // Check if any enemy was hit by a bullet
        for (Bullet bullet : bullets) {
            for (Tank enemy : enemies) {
                if (isEnemyHit(enemy, bullet)) {
                    // Enemy was hit - increase score
                    this.score += 50;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if the player tank was hit by a bullet.
     * 
     * @param player the player tank
     * @param bullet the bullet to check
     * @return true if player was hit, false otherwise
     */
    private boolean isPlayerHit(Tank player, Bullet bullet) {
        // Simple bounding box collision detection
        // Assuming tank size is 30x30 and bullet size is 5x5
        int tankSize = 30;
        int bulletSize = 5;
        
        // Calculate center points
        int tankCenterX = player.getX() + tankSize / 2;
        int tankCenterY = player.getY() + tankSize / 2;
        int bulletCenterX = bullet.getX() + bulletSize / 2;
        int bulletCenterY = bullet.getY() + bulletSize / 2;
        
        // Calculate distance between centers
        int dx = tankCenterX - bulletCenterX;
        int dy = tankCenterY - bulletCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision occurs if distance is less than sum of half sizes
        return distance < (tankSize / 2 + bulletSize / 2);
    }
    
    /**
     * Checks if an enemy tank was hit by a bullet.
     * 
     * @param enemy the enemy tank
     * @param bullet the bullet to check
     * @return true if enemy was hit, false otherwise
     */
    private boolean isEnemyHit(Tank enemy, Bullet bullet) {
        // Simple bounding box collision detection
        // Assuming tank size is 30x30 and bullet size is 5x5
        int tankSize = 30;
        int bulletSize = 5;
        
        // Calculate center points
        int tankCenterX = enemy.getX() + tankSize / 2;
        int tankCenterY = enemy.getY() + tankSize / 2;
        int bulletCenterX = bullet.getX() + bulletSize / 2;
        int bulletCenterY = bullet.getY() + bulletSize / 2;
        
        // Calculate distance between centers
        int dx = tankCenterX - bulletCenterX;
        int dy = tankCenterY - bulletCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision occurs if distance is less than sum of half sizes
        return distance < (tankSize / 2 + bulletSize / 2);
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