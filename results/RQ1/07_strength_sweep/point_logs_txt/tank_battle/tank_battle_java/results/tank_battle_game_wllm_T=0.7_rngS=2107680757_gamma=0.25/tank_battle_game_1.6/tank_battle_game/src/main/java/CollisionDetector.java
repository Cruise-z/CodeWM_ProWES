/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, as well as
     * bullets and map boundaries.
     * 
     * @param game The game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map boundaries
            if (bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth() ||
                bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight()) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * This simple implementation uses bounding box collision detection.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        // Assume bullet is 5x5 and tank is 30x30
        int bulletSize = 5;
        int tankSize = 30;
        
        return (bullet.getX() < tank.getX() + tankSize &&
                bullet.getX() + bulletSize > tank.getX() &&
                bullet.getY() < tank.getY() + tankSize &&
                bullet.getY() + bulletSize > tank.getY());
    }
}