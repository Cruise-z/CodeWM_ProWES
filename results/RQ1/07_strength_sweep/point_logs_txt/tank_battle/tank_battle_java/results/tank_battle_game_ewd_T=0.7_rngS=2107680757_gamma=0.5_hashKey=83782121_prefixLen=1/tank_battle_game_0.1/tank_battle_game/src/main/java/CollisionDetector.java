/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.setHealth(enemy.getHealth() - 10);
                    // In a real implementation, we might mark the bullet as inactive
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision (e.g., reduce health, remove bullet)
                player.setHealth(player.getHealth() - 10);
                // In a real implementation, we might mark the bullet as inactive
            }
        }
    }
    
    /**
     * Detects collisions between player tank and enemy tanks.
     * 
     * @param player Player tank to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     */
    public void detectCollisions(Tank player, Tank[] enemies) {
        if (player == null) return;
        
        for (Tank enemy : enemies) {
            if (enemy == null) continue;
            
            if (isColliding(player, enemy)) {
                // Handle collision (e.g., reduce health, stop movement)
                player.setHealth(player.getHealth() - 5);
                enemy.setHealth(enemy.getHealth() - 5);
            }
        }
    }
    
    /**
     * Detects collisions between bullets and map boundaries.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param map Map object containing boundaries
     */
    public void detectCollisions(Bullet[] bullets, Map map) {
        if (map == null) return;
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Check if bullet position is outside boundaries
            if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                // Handle bullet out of bounds (e.g., remove bullet)
                // In a real implementation, we might mark the bullet as inactive
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Tank entity2) {
        // Simple distance-based collision detection
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision radius of 20 units
        int collisionRadius = 20;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * 
     * @param bullet Bullet to check
     * @param tank Tank to check
     * @return true if bullet and tank are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple distance-based collision detection
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision radius of 10 units
        int collisionRadius = 10;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}