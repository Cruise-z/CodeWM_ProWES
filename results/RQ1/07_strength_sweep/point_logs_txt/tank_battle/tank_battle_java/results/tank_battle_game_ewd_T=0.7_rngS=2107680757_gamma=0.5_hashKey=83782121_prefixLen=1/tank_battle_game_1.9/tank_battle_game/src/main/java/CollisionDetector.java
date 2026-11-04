/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including bullets and tanks.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player and enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(bullets, player, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        if (player == null) {
            return;
        }
        
        int playerX = player.getX();
        int playerY = player.getY();
        
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple distance-based collision detection
                int dx = playerX - enemyX;
                int dy = playerY - enemyY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming tank size is 30x30 pixels, collision radius is 15
                if (distanceSquared < 900) { // 30*30 = 900
                    // Reduce health for both tanks
                    player.health -= 10;
                    enemy.health -= 10;
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets
     * @param player The player tank
     * @param enemies Array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        if (player == null) {
            return;
        }
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with player tank
            if (player.getHealth() > 0) {
                int playerX = player.getX();
                int playerY = player.getY();
                
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                int distanceSquared = dx * dx + dy * dy;
                
                if (distanceSquared < 900) { // 30*30 = 900
                    player.health -= 10;
                    // Remove bullet
                    for (int i = 0; i < bullets.length; i++) {
                        if (bullets[i] == bullet) {
                            bullets[i] = null;
                            break;
                        }
                    }
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    int enemyX = enemy.getX();
                    int enemyY = enemy.getY();
                    
                    int dx = bulletX - enemyX;
                    int dy = bulletY - enemyY;
                    int distanceSquared = dx * dx + dy * dy;
                    
                    if (distanceSquared < 900) { // 30*30 = 900
                        enemy.health -= 10;
                        // Remove bullet
                        for (int i = 0; i < bullets.length; i++) {
                            if (bullets[i] == bullet) {
                                bullets[i] = null;
                                break;
                            }
                        }
                        break; // No need to check remaining enemies for this bullet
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
        if (map == null) {
            return;
        }
        
        Rectangle boundaries = map.getBoundaries();
        
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                if (!boundaries.contains(bulletX, bulletY)) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
    }
}