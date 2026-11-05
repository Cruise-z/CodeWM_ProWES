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
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null || !enemy.isAlive()) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.health -= 10;
                }
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive() && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.health -= 10;
            }
        }
    }
    
    /**
     * Detects boundary collision between a tank and the map.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map to check against
     */
    public void detectBoundaryCollision(Tank tank, Map map) {
        if (tank == null) return;
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside the map boundaries
        if (tankX < boundaries.x || 
            tankY < boundaries.y || 
            tankX + 40 > boundaries.x + boundaries.width || 
            tankY + 40 > boundaries.y + boundaries.height) {
            
            // Handle boundary collision - reduce tank health
            tank.health -= 5;
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) return false;
        
        int bulletLeft = bullet.getX();
        int bulletRight = bullet.getX() + bullet.getWidth();
        int bulletTop = bullet.getY();
        int bulletBottom = bullet.getY() + bullet.getHeight();
        
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + 40; // Assuming tank width is 40
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + 40; // Assuming tank height is 40
        
        return bulletRight > tankLeft && 
               bulletLeft < tankRight && 
               bulletBottom > tankTop && 
               bulletTop < tankBottom;
    }
}