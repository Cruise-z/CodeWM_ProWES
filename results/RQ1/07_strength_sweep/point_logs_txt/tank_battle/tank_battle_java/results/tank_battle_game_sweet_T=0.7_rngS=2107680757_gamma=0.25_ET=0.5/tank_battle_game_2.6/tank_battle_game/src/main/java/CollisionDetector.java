/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player and enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and tanks/enemies
        checkBulletTankCollisions(bullets, player, enemies);
        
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
        // Get player tank boundaries
        int playerX = player.getX();
        int playerY = player.getY();
        int playerWidth = 40;
        int playerHeight = 40;
        
        // Check each enemy tank for collision with player
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                int enemyWidth = 40;
                int enemyHeight = 40;
                
                // Simple rectangle collision detection
                if (playerX < enemyX + enemyWidth &&
                    playerX + playerWidth > enemyX &&
                    playerY < enemyY + enemyHeight &&
                    playerY + playerHeight > enemyY) {
                    
                    // Handle collision - reduce health for both tanks
                    player.setHealth(player.getHealth() - 10);
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks/enemies.
     *
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Get player tank boundaries
        int playerX = player.getX();
        int playerY = player.getY();
        int playerWidth = 40;
        int playerHeight = 40;
        
        // Check each bullet for collision with tanks
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check collision with player tank
                if (bulletX < playerX + playerWidth &&
                    bulletX + 5 > playerX &&
                    bulletY < playerY + playerHeight &&
                    bulletY + 5 > playerY) {
                    
                    // Handle collision - reduce player health
                    player.setHealth(player.getHealth() - 5);
                    bullet.deactivate(); // Deactivate bullet on hit
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        int enemyX = enemy.getX();
                        int enemyY = enemy.getY();
                        int enemyWidth = 40;
                        int enemyHeight = 40;
                        
                        // Simple rectangle collision detection
                        if (bulletX < enemyX + enemyWidth &&
                            bulletX + 5 > enemyX &&
                            bulletY < enemyY + enemyHeight &&
                            bulletY + 5 > enemyY) {
                            
                            // Handle collision - reduce enemy health
                            enemy.setHealth(enemy.getHealth() - 10);
                            bullet.deactivate(); // Deactivate bullet on hit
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
        // Get map boundaries
        Map.Rectangle mapBounds = map.getBoundaries();
        int mapWidth = mapBounds.getWidth();
        int mapHeight = mapBounds.getHeight();
        
        // Check each bullet for collision with map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check if bullet is outside map boundaries
                if (bulletX < 0 || bulletX > mapWidth || 
                    bulletY < 0 || bulletY > mapHeight) {
                    
                    bullet.deactivate(); // Deactivate bullet on boundary hit
                }
            }
        }
    }
}