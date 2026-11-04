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
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming a fixed size for collision detection (e.g., 20x20)
        final int COLLISION_SIZE = 20;
        
        return Math.abs(x1 - x2) < COLLISION_SIZE && Math.abs(y1 - y2) < COLLISION_SIZE;
    }
}