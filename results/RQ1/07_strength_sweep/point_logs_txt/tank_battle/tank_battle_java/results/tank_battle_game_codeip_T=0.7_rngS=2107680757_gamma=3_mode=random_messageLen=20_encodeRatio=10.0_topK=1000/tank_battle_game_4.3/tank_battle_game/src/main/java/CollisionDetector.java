/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks, as well as 
     * bullets and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundaries
            if (bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth() ||
                bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight()) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Apply damage to player
                    player.setHealth(player.getHealth() - bullet.getDamage());
                    // Remove the bullet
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
                
                // Check if bullet collides with enemy
                if (isColliding(bullet, enemy)) {
                    // Apply damage to enemy
                    enemy.setHealth(enemy.getHealth() - bullet.getDamage());
                    // Remove the bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game objects are colliding.
     * This is a simple axis-aligned bounding box (AABB) collision detection.
     *
     * @param obj1 first game object (bullet or tank)
     * @param obj2 second game object (bullet or tank)
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameEntity obj1, GameEntity obj2) {
        // Calculate the boundaries of both objects
        int obj1Left = obj1.getX();
        int obj1Right = obj1.getX() + obj1.getSize();
        int obj1Top = obj1.getY();
        int obj1Bottom = obj1.getY() + obj1.getSize();
        
        int obj2Left = obj2.getX();
        int obj2Right = obj2.getX() + obj2.getSize();
        int obj2Top = obj2.getY();
        int obj2Bottom = obj2.getY() + obj2.getSize();
        
        // Check for overlap on both axes
        return obj1Left < obj2Right && 
               obj1Right > obj2Left && 
               obj1Top < obj2Bottom && 
               obj1Bottom > obj2Top;
    }
    
    /**
     * Interface for game entities that can be checked for collision.
     * This interface defines the basic properties needed for collision detection.
     */
    private interface GameEntity {
        /**
         * Gets the x coordinate of the entity.
         *
         * @return x coordinate
         */
        int getX();
        
        /**
         * Gets the y coordinate of the entity.
         *
         * @return y coordinate
         */
        int getY();
        
        /**
         * Gets the size of the entity (assumed to be square).
         *
         * @return size of the entity
         */
        int getSize();
    }
}