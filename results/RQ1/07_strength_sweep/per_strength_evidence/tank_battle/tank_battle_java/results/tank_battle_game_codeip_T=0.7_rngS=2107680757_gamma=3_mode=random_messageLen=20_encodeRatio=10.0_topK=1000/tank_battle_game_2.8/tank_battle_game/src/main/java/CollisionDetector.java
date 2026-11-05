/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements collision checks for bullets and tanks, as well as boundary collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.takeDamage(10);
                // Remove the bullet after collision
                // In a real implementation, this would involve removing the bullet from the array
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.takeDamage(10);
                    // Remove the bullet after collision
                    // In a real implementation, this would involve removing the bullet from the array
                }
            }
        }
    }
    
    /**
     * Detects collisions between bullets and map boundaries.
     * 
     * @param bullets array of bullets to check for boundary collisions
     * @param map the game map containing boundaries
     */
    public void detectBoundaryCollisions(Bullet[] bullets, Map map) {
        Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (bullet.getX() < boundaries.x || 
                bullet.getX() > boundaries.x + boundaries.width ||
                bullet.getY() < boundaries.y || 
                bullet.getY() > boundaries.y + boundaries.height) {
                // Remove the bullet after boundary collision
                // In a real implementation, this would involve removing the bullet from the array
            }
        }
    }
    
    /**
     * Helper method to check if two entities are colliding.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple circle-based collision detection
        // In a real implementation, this might be more sophisticated
        int distanceX = entity1.getX() - entity2.getX();
        int distanceY = entity1.getY() - entity2.getY();
        int distanceSquared = distanceX * distanceX + distanceY * distanceY;
        
        // Assuming both entities have a radius of 10 for collision detection
        int radiusSum = 10 + 10;
        int radiusSumSquared = radiusSum * radiusSum;
        
        return distanceSquared <= radiusSumSquared;
    }
}