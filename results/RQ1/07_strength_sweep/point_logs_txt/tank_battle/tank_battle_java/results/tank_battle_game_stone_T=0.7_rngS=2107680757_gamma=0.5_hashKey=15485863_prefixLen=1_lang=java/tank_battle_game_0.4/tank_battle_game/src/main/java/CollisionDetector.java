/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * bullets, tanks, and map boundaries.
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
                    enemy.getHealth(); // Placeholder for actual collision handling
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // Placeholder for actual collision handling
            }
        }
    }
    
    /**
     * Checks boundary collision between a tank and the map.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        if (tank == null || map == null) return;
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        java.awt.Rectangle tankBounds = new java.awt.Rectangle(
            tank.getX(), 
            tank.getY(), 
            tank.getWidth(), 
            tank.getHeight()
        );
        
        // Check if tank is outside map boundaries
        if (!boundaries.contains(tankBounds)) {
            // Handle boundary collision - potentially reset tank position or reduce health
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) return false;
        
        java.awt.Rectangle rect1 = new java.awt.Rectangle(
            entity1.getX(), 
            entity1.getY(), 
            entity1.getWidth(), 
            entity1.getHeight()
        );
        
        java.awt.Rectangle rect2 = new java.awt.Rectangle(
            entity2.getX(), 
            entity2.getY(), 
            entity2.getWidth(), 
            entity2.getHeight()
        );
        
        return rect1.intersects(rect2);
    }
}