/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /** 
     * Detects collisions between game entities including bullets and tanks.
     * Checks for collisions between bullets and tanks, and updates the game state accordingly.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for player bullets with enemies
        for (Bullet bullet : bullets) {
            if (bullet == null || !bullet.isActive()) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume tank has a radius of 20 for collision detection
                int collisionRadius = 20;
                if (distanceSquared < collisionRadius * collisionRadius) {
                    // Collision detected - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 25);
                    
                    // Deactivate the bullet
                    bullet.deactivate();
                    
                    // Break inner loop since bullet is now deactivated
                    break;
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume tank has a radius of 20 for collision detection
                int collisionRadius = 20;
                if (distanceSquared < collisionRadius * collisionRadius) {
                    // Collision detected - reduce player health
                    player.setHealth(player.getHealth() - 25);
                    
                    // Deactivate the bullet
                    bullet.deactivate();
                }
            }
            
            // Check if bullet is out of bounds
            if (bullet.getX() < 0 || bullet.getX() > mapBounds.width || 
                bullet.getY() < 0 || bullet.getY() > mapBounds.height) {
                bullet.deactivate();
            }
        }
        
        // Check collisions for enemy bullets with player
        for (Tank enemy : enemies) {
            if (enemy == null || enemy.getHealth() <= 0) {
                continue;
            }
            
            // Each enemy can fire bullets - we'll simulate this by checking
            // if an enemy bullet exists and check against player
            // Note: In a more complete implementation, enemies would have a 
            // bullet firing mechanism similar to player
        }
    }
}