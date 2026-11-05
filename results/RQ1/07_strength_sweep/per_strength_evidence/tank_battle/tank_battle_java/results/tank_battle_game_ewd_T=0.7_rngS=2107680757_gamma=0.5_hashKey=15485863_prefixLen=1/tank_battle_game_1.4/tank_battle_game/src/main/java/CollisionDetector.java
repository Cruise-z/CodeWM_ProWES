/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets to check
     * @param enemies array of enemy tanks to check
     * @param player player tank to check
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet after hit
                    // In a real implementation, we would mark the bullet as inactive
                    // For simplicity, we'll assume bullet removal happens elsewhere
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0 && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet after hit
                // In a real implementation, we would mark the bullet as inactive
            }
        }
    }
    
    /**
     * Detects boundary collisions for tanks against the map.
     * 
     * @param tanks array of tanks to check
     * @param map the game map
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        if (tanks == null || map == null) {
            return;
        }
        
        Map.Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null || tank.getHealth() <= 0) {
                continue;
            }
            
            // Check if tank is outside map boundaries
            if (tank.getX() < boundaries.getX() || 
                tank.getY() < boundaries.getY() || 
                tank.getX() > boundaries.getX() + boundaries.getWidth() || 
                tank.getY() > boundaries.getY() + boundaries.getHeight()) {
                
                // Handle boundary collision - reduce tank health
                tank.setHealth(tank.getHealth() - 5);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Simple collision detection based on distance
        // In a real implementation, this would be more sophisticated
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision radius of 20 units for simplicity
        int collisionRadius = 20;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Interface for game entities that can be checked for collision.
     */
    private interface GameEntity {
        int getX();
        int getY();
    }
}