/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            // Handle collision - enemy takes damage
                            enemy.takeDamage(25); // Damage dealt by bullet
                        }
                    }
                }
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    if (isColliding(bullet, player)) {
                        // Handle collision - player takes damage
                        player.takeDamage(25); // Damage dealt by bullet
                    }
                }
            }
        }
    }
    
    /**
     * Detects collisions between game entities and map boundaries.
     * This method checks if any entity has moved outside the map boundaries.
     * 
     * @param entities Array of entities to check for boundary collisions
     * @param map The game map whose boundaries are used for collision detection
     */
    public void detectBoundaryCollisions(Object[] entities, Map map) {
        Rectangle boundaries = map.getBoundaries();
        
        for (Object entity : entities) {
            if (entity instanceof Tank) {
                Tank tank = (Tank) entity;
                if (tank.getHealth() > 0) {
                    // Check if tank is outside boundaries
                    if (tank.getX() < boundaries.x || 
                        tank.getY() < boundaries.y || 
                        tank.getX() > boundaries.x + boundaries.width || 
                        tank.getY() > boundaries.y + boundaries.height) {
                        
                        // Handle boundary collision - tank takes damage or is removed
                        tank.takeDamage(50); // Damage for hitting boundary
                    }
                }
            } else if (entity instanceof Bullet) {
                Bullet bullet = (Bullet) entity;
                // Check if bullet is outside boundaries
                if (bullet.getY() < boundaries.y || 
                    bullet.getY() > boundaries.y + boundaries.height) {
                    
                    // Remove bullet when it goes out of bounds
                    // Note: This requires some mechanism to remove the bullet from the array
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Object entity1, Object entity2) {
        // Simple collision detection based on position
        // This assumes both entities have getX() and getY() methods
        if (entity1 instanceof Bullet && entity2 instanceof Tank) {
            Bullet bullet = (Bullet) entity1;
            Tank tank = (Tank) entity2;
            
            // Simple distance-based collision check
            int dx = bullet.getX() - tank.getX();
            int dy = bullet.getY() - tank.getY();
            int distanceSquared = dx * dx + dy * dy;
            
            // Assuming a collision radius of 20 units for simplicity
            return distanceSquared < 400; // 20 * 20
        } else if (entity1 instanceof Tank && entity2 instanceof Bullet) {
            return isColliding(entity2, entity1); // Swap parameters
        }
        
        return false;
    }
}