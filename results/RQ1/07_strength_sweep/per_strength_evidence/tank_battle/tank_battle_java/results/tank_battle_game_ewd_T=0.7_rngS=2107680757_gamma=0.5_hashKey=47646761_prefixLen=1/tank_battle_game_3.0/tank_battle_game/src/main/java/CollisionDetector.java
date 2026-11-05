/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param player The player's tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of active bullets
     * @param map The game map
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
            
            // Check if bullet is out of bounds
            if (isOutOfBounds(bullet, boundaries)) {
                // Remove bullet from array (mark as null)
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from array (mark as null)
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet from array (mark as null)
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is out of the map boundaries.
     * 
     * @param bullet The bullet to check
     * @param boundaries The map boundaries
     * @return true if the bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map.Rectangle boundaries) {
        return bullet.getY() < boundaries.getY() || 
               bullet.getY() > boundaries.getY() + boundaries.getHeight() ||
               bullet.getX() < boundaries.getX() || 
               bullet.getX() > boundaries.getX() + boundaries.getWidth();
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, this uses a basic bounding box collision detection.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet is within tank's bounds
        // Assuming tank is represented as a 20x20 square for collision purposes
        int tankSize = 20;
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX >= tankX && 
               bulletX <= tankX + tankSize && 
               bulletY >= tankY && 
               bulletY <= tankY + tankSize;
    }
}