/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating scores accordingly.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get all bullets from the game
        Bullet[] bullets = game.getBullets();
        
        // Get all tanks (player and enemies)
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        
        // Create a list to store active bullets after collision checks
        Bullet[] activeBullets = new Bullet[0];
        
        // Check each bullet against all tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            boolean bulletActive = true;
            
            // Check collision with player tank
            if (checkCollision(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                bulletActive = false;
            }
            
            // Check collision with enemy tanks
            for (int i = 0; i < enemies.length; i++) {
                Tank enemy = enemies[i];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (checkCollision(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    bulletActive = false;
                    
                    // Update score when enemy is hit
                    game.getScoreBoard().updateScore(10);
                }
            }
            
            // If bullet is still active, add it to the active bullets list
            if (bulletActive) {
                Bullet[] temp = new Bullet[activeBullets.length + 1];
                System.arraycopy(activeBullets, 0, temp, 0, activeBullets.length);
                temp[activeBullets.length] = bullet;
                activeBullets = temp;
            }
        }
        
        // Update the game's bullet array with only active bullets
        game.setBullets(activeBullets);
    }
    
    /**
     * Checks if two game entities (bullet and tank) collide.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if collision occurs, false otherwise
     */
    private boolean checkCollision(Bullet bullet, Tank tank) {
        // Get bullet properties
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Get tank properties
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 50;  // As defined in Tank class
        int tankHeight = 50; // As defined in Tank class
        
        // Simple axis-aligned bounding box collision detection
        return bulletX < tankX + tankWidth &&
               bulletX + bulletWidth > tankX &&
               bulletY < tankY + tankHeight &&
               bulletY + bulletHeight > tankY;
    }
}