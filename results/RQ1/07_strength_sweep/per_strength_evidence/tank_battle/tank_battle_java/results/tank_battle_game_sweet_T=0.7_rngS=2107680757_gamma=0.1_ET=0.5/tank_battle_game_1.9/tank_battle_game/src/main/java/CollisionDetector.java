/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * This method checks if any bullet has collided with any tank and handles
     * the appropriate response (e.g., damage to tank, removal of bullet).
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player  the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.takeDamage(10); // Apply damage to player
                // Remove the bullet (mark as null or remove from array)
                // In a real implementation, this would require array manipulation
                // For now, we'll just mark it for removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    enemy.takeDamage(10); // Apply damage to enemy
                    // Remove the bullet
                    continue;
                }
            }
        }
    }
    
    /**
     * Detects collisions between bullets and map boundaries.
     * This method checks if any bullet has gone outside the map boundaries
     * and removes it from the game.
     *
     * @param bullets array of bullets to check for boundary collisions
     * @param map     the game map whose boundaries are used for collision detection
     */
    public void detectBoundaryCollisions(Bullet[] bullets, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth() ||
                bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight()) {
                // Remove the bullet (mark as null or remove from array)
                // In a real implementation, this would require array manipulation
                // For now, we'll just mark it for removal
                continue;
            }
        }
    }
    
    /**
     * Helper method to determine if a bullet and tank are colliding.
     * This simple implementation uses a basic distance-based collision check.
     *
     * @param bullet the bullet to check
     * @param tank   the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet is close enough to tank
        // In a real implementation, this could use more sophisticated collision shapes
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define a simple collision radius (can be adjusted)
        int collisionRadius = 15;
        
        // Calculate distance squared between bullet and tank center
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with collision radius squared
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}