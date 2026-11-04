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
            
            // Check collision with player tank
            if (checkBulletTankCollision(bullet, player)) {
                // Handle player hit
                player.takeDamage(10);
                // Remove bullet (it's destroyed on impact)
                // Note: Actual removal would need to be handled by caller
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                if (checkBulletTankCollision(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.takeDamage(10);
                    // Remove bullet (it's destroyed on impact)
                    // Note: Actual removal would need to be handled by caller
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet collides with a tank.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean checkBulletTankCollision(Bullet bullet, Tank tank) {
        // Simple rectangle-based collision detection
        int bulletLeft = bullet.getX();
        int bulletRight = bullet.getX() + bullet.getWidth();
        int bulletTop = bullet.getY();
        int bulletBottom = bullet.getY() + bullet.getHeight();
        
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + 40; // Tank width is 40
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + 40; // Tank height is 40
        
        return bulletLeft < tankRight && 
               bulletRight > tankLeft && 
               bulletTop < tankBottom && 
               bulletBottom > tankTop;
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank The tank to check
     * @param map The map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside boundaries
        if (tankX < boundaries.x) {
            tank.setX(boundaries.x);
        }
        if (tankX + 40 > boundaries.x + boundaries.width) { // Tank width is 40
            tank.setX(boundaries.x + boundaries.width - 40);
        }
        if (tankY < boundaries.y) {
            tank.setY(boundaries.y);
        }
        if (tankY + 40 > boundaries.y + boundaries.height) { // Tank height is 40
            tank.setY(boundaries.y + boundaries.height - 40);
        }
    }
}