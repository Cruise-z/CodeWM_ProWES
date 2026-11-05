/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between player, enemies, bullets, and map boundaries.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player and enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and enemies
        checkBulletEnemyCollisions(bullets, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        // Simple collision detection - check if player tank collides with any enemy
        for (Tank enemy : enemies) {
            if (enemy != null) {
                // For simplicity, we'll consider a collision if tanks are at the same position
                if (player.getX() == enemy.getX() && player.getY() == enemy.getY()) {
                    // Handle collision - reduce health or end game
                    // In a real implementation, this would trigger appropriate game logic
                    player.setHealth(player.getHealth() - 10);
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and enemy tanks.
     * 
     * @param bullets array of bullets
     * @param enemies array of enemy tanks
     */
    private void checkBulletEnemyCollisions(Bullet[] bullets, Tank[] enemies) {
        // Check each bullet against each enemy
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        // Simple collision detection - check if bullet and enemy are at the same position
                        if (bullet.getX() == enemy.getX() && bullet.getY() == enemy.getY()) {
                            // Handle collision - remove bullet and reduce enemy health
                            bullets[i] = null;
                            enemy.setHealth(enemy.getHealth() - 20);
                            
                            // Remove dead enemies
                            if (enemy.getHealth() <= 0) {
                                // In a real implementation, we might want to mark the enemy as destroyed
                                // For now, we just set it to null
                                // Note: This assumes enemies can be removed from the array
                            }
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * 
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        // Check each bullet against map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check if bullet is outside map boundaries
                if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                    // Remove bullet that went out of bounds
                    bullets[i] = null;
                }
            }
        }
    }
}