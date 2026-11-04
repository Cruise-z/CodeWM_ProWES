/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            // Handle collision - reduce enemy health
                            enemy.health -= 10;
                        }
                    }
                }
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    if (isColliding(bullet, player)) {
                        // Handle collision - reduce player health
                        player.health -= 10;
                    }
                }
            }
        }
    }
    
    /**
     * Checks boundary collision for a tank against the map.
     * 
     * @param tank the tank to check for boundary collision
     * @param map the map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        int minX = boundaries.x;
        int minY = boundaries.y;
        int maxX = minX + boundaries.width;
        int maxY = minY + boundaries.height;
        
        // Check if tank is outside boundaries
        if (tank.getX() < minX || tank.getX() > maxX || 
            tank.getY() < minY || tank.getY() > maxY) {
            // Handle boundary collision - reset tank position or reduce health
            tank.health -= 5;
        }
    }
    
    /**
     * Determines if two entities are colliding.
     * 
     * @param bullet the bullet entity
     * @param tank the tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return false;
        }
        
        // Simple collision detection - check if bullet position matches tank position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}