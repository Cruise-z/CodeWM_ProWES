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
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player and enemies
        checkTankToTankCollisions(player, enemies);
        
        // Check collisions between bullets and tanks
        checkBulletToTankCollisions(bullets, player, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletToMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkTankToTankCollisions(Tank player, Tank[] enemies) {
        // Check player against each enemy
        for (Tank enemy : enemies) {
            if (enemy != null && isColliding(player, enemy)) {
                // Handle tank-to-tank collision
                // In a real implementation, this might reduce health or trigger other effects
                player.setHealth(player.getHealth() - 1);
                enemy.setHealth(enemy.getHealth() - 1);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     * 
     * @param bullets array of active bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletToTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    player.setHealth(player.getHealth() - 1);
                    bullets[i] = null; // Remove bullet
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    Tank enemy = enemies[j];
                    if (enemy != null && isColliding(bullet, enemy)) {
                        enemy.setHealth(enemy.getHealth() - 1);
                        bullets[i] = null; // Remove bullet
                        break; // Break inner loop since bullet is destroyed
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * 
     * @param bullets array of active bullets
     * @param map the game map
     */
    private void checkBulletToMapCollisions(Bullet[] bullets, Map map) {
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                if (!isWithinBounds(bullet, map)) {
                    bullets[i] = null; // Remove bullet
                }
            }
        }
    }
    
    /**
     * Checks if two game objects are colliding.
     * 
     * @param obj1 first game object
     * @param obj2 second game object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameEntity obj1, GameEntity obj2) {
        // Simple bounding box collision detection
        int x1 = obj1.getX();
        int y1 = obj1.getY();
        int size1 = obj1.getSize();
        
        int x2 = obj2.getX();
        int y2 = obj2.getY();
        int size2 = obj2.getSize();
        
        return (x1 < x2 + size2 &&
                x1 + size1 > x2 &&
                y1 < y2 + size2 &&
                y1 + size1 > y2);
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     * 
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Map map) {
        int x = bullet.getX();
        int y = bullet.getY();
        var boundaries = map.getBoundaries();
        return boundaries.contains(x, y);
    }
}