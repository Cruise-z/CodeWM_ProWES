/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    player.takeDamage(10);
                    bullet.deactivate();
                    continue;
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.isAlive()) {
                        if (isColliding(bullet, enemy)) {
                            enemy.takeDamage(10);
                            bullet.deactivate();
                            break;
                        }
                    }
                }
            }
        }
        
        // Check if bullets go off-screen and deactivate them
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                if (isOffScreen(bullet, map)) {
                    bullet.deactivate();
                }
            }
        }
    }
    
    /**
     * Checks if a bullet collides with a tank.
     * Uses simple rectangle intersection for collision detection.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Define bullet bounds (simple rectangle)
        int bulletLeft = bullet.getX();
        int bulletRight = bullet.getX() + 5; // Assuming bullet width is 5
        int bulletTop = bullet.getY();
        int bulletBottom = bullet.getY() + 5; // Assuming bullet height is 5
        
        // Define tank bounds (simple rectangle)
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + 40; // Tank width is 40
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + 40; // Tank height is 40
        
        // Check for intersection
        return bulletLeft < tankRight &&
               bulletRight > tankLeft &&
               bulletTop < tankBottom &&
               bulletBottom > tankTop;
    }
    
    /**
     * Checks if a bullet has gone off the screen boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if the bullet is off-screen, false otherwise
     */
    private boolean isOffScreen(Bullet bullet, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is outside boundaries
        return bullet.getX() < boundaries.x || 
               bullet.getY() < boundaries.y || 
               bullet.getX() > boundaries.x + boundaries.width || 
               bullet.getY() > boundaries.y + boundaries.height;
    }
}