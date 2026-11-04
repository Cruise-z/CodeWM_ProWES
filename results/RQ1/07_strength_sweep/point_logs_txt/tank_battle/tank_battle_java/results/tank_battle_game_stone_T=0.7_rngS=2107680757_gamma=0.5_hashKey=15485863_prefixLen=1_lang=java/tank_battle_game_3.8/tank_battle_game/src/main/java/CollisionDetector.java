/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after collision
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after collision
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollisions(enemy, map);
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple boundary checking - could be enhanced with tank size
        if (!map.isWithinBoundaries(tankX, tankY)) {
            // Move tank back within bounds
            tank.setX(Math.max(0, Math.min(map.getWidth(), tankX)));
            tank.setY(Math.max(0, Math.min(map.getHeight(), tankY)));
        }
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * 
     * @param tank the tank to check
     * @param bullet the bullet to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        if (tank == null || bullet == null) {
            return false;
        }
        
        // Simple collision detection based on position
        // In a real implementation, this would consider tank size
        return (Math.abs(tank.getX() - bullet.getX()) < 10) && 
               (Math.abs(tank.getY() - bullet.getY()) < 10);
    }
}