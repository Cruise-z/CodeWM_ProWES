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
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // This will be implemented in future
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // This will be implemented in future
                }
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map containing boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        if (tanks == null || map == null) return;
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null || tank.getHealth() <= 0) continue;
            
            // Get tank's bounding rectangle
            java.awt.Rectangle tankBounds = new java.awt.Rectangle(
                tank.getX(), 
                tank.getY(), 
                tank.getWidth(), 
                tank.getHeight()
            );
            
            // Check if tank is outside boundaries
            if (!boundaries.contains(tankBounds)) {
                // Handle boundary collision (e.g., stop movement, bounce back)
                // This is a placeholder for actual boundary handling logic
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