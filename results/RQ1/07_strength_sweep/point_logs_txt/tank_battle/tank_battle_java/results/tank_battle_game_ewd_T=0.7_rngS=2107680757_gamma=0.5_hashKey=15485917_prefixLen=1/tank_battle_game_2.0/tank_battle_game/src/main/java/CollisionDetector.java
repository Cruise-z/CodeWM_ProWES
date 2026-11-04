/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly by removing collided bullets and reducing tank health.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!isWithinBounds(bullet, mapBounds)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(10);
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null or dead enemies
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                // Check if bullet hits enemy
                if (isColliding(bullet, enemy)) {
                    enemy.takeDamage(10);
                    bullets[i] = null;
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     *
     * @param bullet the bullet to check
     * @param mapBounds the map boundaries
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Rectangle mapBounds) {
        return bullet.getX() >= mapBounds.x && 
               bullet.getX() <= mapBounds.x + mapBounds.width &&
               bullet.getY() >= mapBounds.y && 
               bullet.getY() <= mapBounds.y + mapBounds.height;
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 30x30 pixels for collision detection
        int tankSize = 30;
        return bullet.getX() >= tank.getX() && 
               bullet.getX() <= tank.getX() + tankSize &&
               bullet.getY() >= tank.getY() && 
               bullet.getY() <= tank.getY() + tankSize;
    }
}