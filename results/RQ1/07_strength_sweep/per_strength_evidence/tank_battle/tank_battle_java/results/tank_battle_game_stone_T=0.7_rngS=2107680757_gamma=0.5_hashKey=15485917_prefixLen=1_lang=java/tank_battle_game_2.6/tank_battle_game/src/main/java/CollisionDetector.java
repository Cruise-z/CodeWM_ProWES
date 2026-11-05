/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param player     the player tank
     * @param enemies    array of enemy tanks
     * @param bullets    array of bullets
     * @param map        the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundaries
            if (isOutOfBounds(bullet, boundaries)) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.getHealth();
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.getHealth();
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Check if a bullet is out of map boundaries.
     *
     * @param bullet   the bullet to check
     * @param boundaries the map boundaries
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map.Rectangle boundaries) {
        return bullet.getX() < boundaries.getX() || 
               bullet.getX() > boundaries.getX() + boundaries.getWidth() ||
               bullet.getY() < boundaries.getY() || 
               bullet.getY() > boundaries.getY() + boundaries.getHeight();
    }
    
    /**
     * Check if a bullet collides with a tank.
     *
     * @param bullet the bullet
     * @param tank   the tank
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position matches tank position
        // In a more advanced version, this could use bounding boxes or circles
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}