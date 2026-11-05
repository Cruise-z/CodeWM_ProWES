/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with map boundaries
            if (isOutOfBounds(bullet, map)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (isCollision(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isCollision(bullet, enemy)) {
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
     * Checks if a bullet is out of map boundaries.
     * 
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if the bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map map) {
        Rectangle boundaries = map.getBoundaries();
        return bullet.getX() < boundaries.x || 
               bullet.getX() > boundaries.x + boundaries.width ||
               bullet.getY() < boundaries.y || 
               bullet.getY() > boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if two entities (bullet and tank) are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isCollision(Bullet bullet, Tank tank) {
        // Simple collision detection - check if bullet position matches tank position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}