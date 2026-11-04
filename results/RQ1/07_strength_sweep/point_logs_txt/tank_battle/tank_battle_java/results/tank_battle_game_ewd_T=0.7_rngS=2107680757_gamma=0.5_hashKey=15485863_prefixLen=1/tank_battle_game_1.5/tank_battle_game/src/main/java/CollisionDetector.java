/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * bullets and tanks, as well as tanks and map boundaries.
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
            if (bullet != null && !bullet.isHit()) {
                // Check collision with player tank
                if (checkCollision(bullet, player)) {
                    player.takeDamage(25); // Apply damage to player
                    bullet.setHit(); // Mark bullet as hit
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.isAlive()) {
                        if (checkCollision(bullet, enemy)) {
                            enemy.takeDamage(25); // Apply damage to enemy
                            bullet.setHit(); // Mark bullet as hit
                        }
                    }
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
    private boolean checkCollision(Bullet bullet, Tank tank) {
        // Get bullet and tank boundaries
        java.awt.Rectangle bulletBounds = new java.awt.Rectangle(
            bullet.getX(), 
            bullet.getY(), 
            bullet.getWidth(), 
            bullet.getHeight()
        );
        
        java.awt.Rectangle tankBounds = new java.awt.Rectangle(
            tank.getX(), 
            tank.getY(), 
            40, // Tank width
            40  // Tank height
        );
        
        // Check if rectangles intersect
        return bulletBounds.intersects(tankBounds);
    }
    
    /**
     * Checks if tanks collide with map boundaries.
     * 
     * @param tanks Array of tanks to check
     * @param map The map to check against
     */
    public void checkTankBoundaries(Tank[] tanks, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check each tank
        for (Tank tank : tanks) {
            if (tank != null) {
                // Get tank position
                int tankX = tank.getX();
                int tankY = tank.getY();
                
                // Check if tank is outside map boundaries
                if (tankX < boundaries.x) {
                    tank.takeDamage(10); // Apply damage for hitting boundary
                }
                if (tankY < boundaries.y) {
                    tank.takeDamage(10); // Apply damage for hitting boundary
                }
                if (tankX > boundaries.width - 40) { // 40 is tank width
                    tank.takeDamage(10); // Apply damage for hitting boundary
                }
                if (tankY > boundaries.height - 40) { // 40 is tank height
                    tank.takeDamage(10); // Apply damage for hitting boundary
                }
            }
        }
    }
}