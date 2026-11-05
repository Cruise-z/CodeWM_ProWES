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
        // Check collisions between player and enemy tanks
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(bullets, player, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletBoundaryCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        // Get player tank's position and dimensions
        int playerX = player.getX();
        int playerY = player.getY();
        int playerWidth = 40;
        int playerHeight = 40;
        
        // Check collision with each enemy tank
        for (Tank enemy : enemies) {
            if (enemy != null) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                int enemyWidth = 40;
                int enemyHeight = 40;
                
                // Simple rectangle collision detection
                if (playerX < enemyX + enemyWidth &&
                    playerX + playerWidth > enemyX &&
                    playerY < enemyY + enemyHeight &&
                    playerY + playerHeight > enemyY) {
                    
                    // Handle collision - reduce health of both tanks
                    player.setHealth(player.getHealth() - 1);
                    enemy.setHealth(enemy.getHealth() - 1);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     * 
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                int bulletWidth = bullet.getWidth();
                int bulletHeight = bullet.getHeight();
                
                // Check collision with player tank
                if (player != null) {
                    int playerX = player.getX();
                    int playerY = player.getY();
                    int playerWidth = 40;
                    int playerHeight = 40;
                    
                    if (bulletX < playerX + playerWidth &&
                        bulletX + bulletWidth > playerX &&
                        bulletY < playerY + playerHeight &&
                        bulletY + bulletHeight > playerY) {
                        
                        // Handle collision - reduce player health
                        player.setHealth(player.getHealth() - 1);
                        
                        // Remove bullet
                        bullets[i] = null;
                    }
                }
                
                // Check collision with each enemy tank
                for (int j = 0; j < enemies.length; j++) {
                    Tank enemy = enemies[j];
                    if (enemy != null) {
                        int enemyX = enemy.getX();
                        int enemyY = enemy.getY();
                        int enemyWidth = 40;
                        int enemyHeight = 40;
                        
                        if (bulletX < enemyX + enemyWidth &&
                            bulletX + bulletWidth > enemyX &&
                            bulletY < enemyY + enemyHeight &&
                            bulletY + bulletHeight > enemyY) {
                            
                            // Handle collision - reduce enemy health
                            enemy.setHealth(enemy.getHealth() - 1);
                            
                            // Remove bullet
                            bullets[i] = null;
                            
                            // Break inner loop since bullet is destroyed
                            break;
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
    private void checkBulletBoundaryCollisions(Bullet[] bullets, Map map) {
        // Get map boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check if bullet is outside map boundaries
                if (!boundaries.contains(bulletX, bulletY)) {
                    // Remove bullet
                    bullets[i] = null;
                }
            }
        }
    }
}