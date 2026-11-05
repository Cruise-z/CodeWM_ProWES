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
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundary
            if (isOutOfBounds(bullet, mapBounds)) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.getHealth(); // This is just to access the health field
                // In a real implementation, we would reduce player health here
                // and remove the bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.getHealth(); // This is just to access the health field
                    // In a real implementation, we would reduce enemy health here
                    // and remove the bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Check if a bullet is out of map boundaries.
     *
     * @param bullet the bullet to check
     * @param mapBounds the map boundaries
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map.Rectangle mapBounds) {
        return bullet.getX() < mapBounds.getX() || 
               bullet.getX() > mapBounds.getX() + mapBounds.getWidth() ||
               bullet.getY() < mapBounds.getY() || 
               bullet.getY() > mapBounds.getY() + mapBounds.getHeight();
    }
    
    /**
     * Check if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param bullet the bullet
     * @param tank the tank
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection - check if bullet is within tank's area
        // Assuming tank has a fixed size for collision detection
        final int TANK_WIDTH = 30;
        final int TANK_HEIGHT = 30;
        
        return bullet.getX() >= tank.getX() && 
               bullet.getX() <= tank.getX() + TANK_WIDTH &&
               bullet.getY() >= tank.getY() && 
               bullet.getY() <= tank.getY() + TANK_HEIGHT;
    }
}