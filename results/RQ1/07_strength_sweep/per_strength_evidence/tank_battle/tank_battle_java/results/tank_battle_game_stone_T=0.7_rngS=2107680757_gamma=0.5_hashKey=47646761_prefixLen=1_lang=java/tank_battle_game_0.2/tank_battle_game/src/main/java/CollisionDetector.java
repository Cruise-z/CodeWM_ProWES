/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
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
        // Check player-bullet collisions
        checkPlayerBulletCollisions(player, bullets, map);
        
        // Check enemy-bullet collisions
        checkEnemyBulletCollisions(enemies, bullets, map);
        
        // Check tank-map boundary collisions
        checkTankMapBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                checkTankMapBoundaryCollisions(enemy, map);
            }
        }
        
        // Check bullet-map boundary collisions
        checkBulletMapBoundaryCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between player and bullets.
     * 
     * @param player the player tank
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkPlayerBulletCollisions(Tank player, Bullet[] bullets, Map map) {
        // Check each bullet for collision with player
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is within player's bounds
                if (isColliding(player, bullet)) {
                    // Player takes damage
                    player.takeDamage(10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between enemies and bullets.
     * 
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkEnemyBulletCollisions(Tank[] enemies, Bullet[] bullets, Map map) {
        // Check each enemy for collision with bullets
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                // Check each bullet for collision with enemy
                for (Bullet bullet : bullets) {
                    if (bullet != null) {
                        // Check if bullet is within enemy's bounds
                        if (isColliding(enemy, bullet)) {
                            // Enemy takes damage
                            enemy.takeDamage(20);
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between tanks and map boundaries.
     * 
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankMapBoundaryCollisions(Tank tank, Map map) {
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside map boundaries
        if (!map.isWithinBoundaries(tankX, tankY)) {
            // Tank hits boundary, reduce health
            tank.takeDamage(5);
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * 
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBulletMapBoundaryCollisions(Bullet[] bullets, Map map) {
        // Check each bullet for collision with map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                int bulletX = bullets[i].getX();
                int bulletY = bullets[i].getY();
                
                // Check if bullet is outside map boundaries
                if (!map.isWithinBoundaries(bulletX, bulletY)) {
                    // Remove bullet from array
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple collision detection based on distance
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming a collision radius of 20 units
        return distanceSquared < 400; // 20 * 20
    }
}