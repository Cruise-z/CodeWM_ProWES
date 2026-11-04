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
                            enemy.takeDamage(25); // Simple damage value
                        }
                    }
                }
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    if (isColliding(bullet, player)) {
                        // Handle collision - player takes damage
                        player.takeDamage(25); // Simple damage value
                    }
                }
            }
        }
    }
    
    /**
     * Detects boundary collisions for tanks and bullets.
     * This method checks if any tank or bullet has gone out of map boundaries.
     * 
     * @param entities Array of entities (tanks or bullets) to check for boundary collisions
     * @param map The game map that defines boundaries
     */
    public void detectBoundaryCollisions(Object[] entities, Map map) {
        Rectangle boundaries = map.getBoundaries();
        
        for (Object entity : entities) {
            if (entity instanceof Tank) {
                Tank tank = (Tank) entity;
                if (tank.getHealth() <= 0) {
                    continue; // Skip dead tanks
                }
                
                // Check if tank is outside boundaries
                if (tank.getX() < boundaries.x || 
                    tank.getY() < boundaries.y || 
                    tank.getX() > boundaries.x + boundaries.width || 
                    tank.getY() > boundaries.y + boundaries.height) {
                    // Handle boundary collision - tank takes damage or is removed
                    tank.takeDamage(10); // Simple boundary damage
                }
            } else if (entity instanceof Bullet) {
                Bullet bullet = (Bullet) entity;
                
                // Check if bullet is outside boundaries
                if (bullet.getY() < boundaries.y || 
                    bullet.getY() > boundaries.y + boundaries.height) {
                    // Remove bullet when it goes out of bounds
                    // In a real implementation, this might involve marking it for removal
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple implementation using bounding boxes.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a fixed size
        int entity1X = entity1.getX();
        int entity1Y = entity1.getY();
        int entity2X = entity2.getX();
        int entity2Y = entity2.getY();
        
        // Simple collision detection with a fixed size assumption
        // In a real game, each entity might have width and height properties
        final int COLLISION_SIZE = 20;
        
        return (Math.abs(entity1X - entity2X) < COLLISION_SIZE && 
                Math.abs(entity1Y - entity2Y) < COLLISION_SIZE);
    }
}