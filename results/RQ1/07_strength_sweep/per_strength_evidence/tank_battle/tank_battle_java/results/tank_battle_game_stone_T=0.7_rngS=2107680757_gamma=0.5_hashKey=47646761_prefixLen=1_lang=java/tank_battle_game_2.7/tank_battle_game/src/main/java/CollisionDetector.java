/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player collisions with enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check bullets with enemies
        checkBulletEnemyCollisions(bullets, enemies);
        
        // Check bullets with map boundaries
        checkBulletMapCollisions(bullets, map);
        
        // Check player with map boundaries
        checkPlayerMapCollision(player, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        int playerX = player.getX();
        int playerY = player.getY();
        
        for (Tank enemy : enemies) {
            if (enemy != null) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple collision detection - if tanks occupy the same position
                if (playerX == enemyX && playerY == enemyY) {
                    // Handle collision (e.g., reduce health)
                    player.decreaseHealth(10);
                    enemy.decreaseHealth(10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and enemy tanks.
     * 
     * @param bullets Array of bullets
     * @param enemies Array of enemy tanks
     */
    private void checkBulletEnemyCollisions(Bullet[] bullets, Tank[] enemies) {
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        int enemyX = enemy.getX();
                        int enemyY = enemy.getY();
                        
                        // Simple collision detection - if bullet and enemy occupy the same position
                        if (bulletX == enemyX && bulletY == enemyY) {
                            // Handle collision (e.g., deactivate bullet, reduce enemy health)
                            bullet.deactivate();
                            enemy.decreaseHealth(20);
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * 
     * @param bullets Array of bullets
     * @param map The game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check if bullet is outside map boundaries
                if (!map.isInBounds(bulletX, bulletY)) {
                    // Deactivate bullet when it goes out of bounds
                    bullet.deactivate();
                }
            }
        }
    }
    
    /**
     * Checks for collisions between the player tank and map boundaries.
     * 
     * @param player The player tank
     * @param map The game map
     */
    private void checkPlayerMapCollision(Tank player, Map map) {
        int playerX = player.getX();
        int playerY = player.getY();
        
        // Check if player is outside map boundaries
        if (!map.isInBounds(playerX, playerY)) {
            // Handle boundary collision (e.g., stop movement or reduce health)
            player.decreaseHealth(5);
        }
    }
}