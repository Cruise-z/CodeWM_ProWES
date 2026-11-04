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
                    // Handle collision - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.setHealth(player.getHealth() - 10);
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
                // Handle collision - reduce both tanks' health
                player.setHealth(player.getHealth() - 5);
                enemy.setHealth(enemy.getHealth() - 5);
            }
        }
    }
    
    /**
     * Detects collisions between bullets and map boundaries.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param map Map object to check against
     */
    public void detectCollisions(Bullet[] bullets, Map map) {
        if (map == null) return;
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Check if bullet position is outside boundaries
            if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                // Handle bullet out of bounds - remove bullet
                // Note: Actual removal would require modifying the bullet array
                // This is a placeholder for the collision handling logic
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
        
        // Simple circle-based collision detection
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both entities have a radius of 20 for collision detection
        int radiusSum = 20 + 20;
        return distanceSquared <= radiusSum * radiusSum;
    }
}