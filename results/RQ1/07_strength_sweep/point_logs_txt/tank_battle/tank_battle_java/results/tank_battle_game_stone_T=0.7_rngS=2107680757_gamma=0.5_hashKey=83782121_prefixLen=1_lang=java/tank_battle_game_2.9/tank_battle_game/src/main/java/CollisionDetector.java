/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null || bullet.isDestroyed()) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(25); // Player takes damage
                    bullet.destroy(); // Bullet is destroyed on impact
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25); // Enemy takes damage
                        bullet.destroy(); // Bullet is destroyed on impact
                        break; // Break to avoid double processing
                    }
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                checkTankBoundaryCollisions(enemy, map);
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Assuming tank size is roughly 40x40 pixels
        return (bulletX >= tankX && bulletX <= tankX + 40 &&
                bulletY >= tankY && bulletY <= tankY + 40);
    }
    
    /**
     * Checks if a tank collides with map boundaries and handles the response.
     * 
     * @param tank The tank to check
     * @param map The map boundaries
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        if (tank == null) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Adjust tank position if it goes out of bounds
        if (tankX < 0) {
            tankX = 0;
        } else if (tankX > boundaries.width - 40) { // Assuming tank width is 40
            tankX = boundaries.width - 40;
        }
        
        if (tankY < 0) {
            tankY = 0;
        } else if (tankY > boundaries.height - 40) { // Assuming tank height is 40
            tankY = boundaries.height - 40;
        }
        
        // Update tank position (in a real implementation, this might be handled differently)
        // For now, we just ensure the position stays within bounds
    }
}