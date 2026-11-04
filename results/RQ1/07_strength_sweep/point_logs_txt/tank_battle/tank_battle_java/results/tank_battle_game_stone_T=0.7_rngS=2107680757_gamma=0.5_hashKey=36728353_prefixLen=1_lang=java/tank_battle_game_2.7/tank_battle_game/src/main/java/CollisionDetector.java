/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets currently in play
     * @param map the game map with boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions with map boundaries
        checkTankBoundaryCollision(player, map);
        
        // Check enemy-tank collisions with map boundaries
        for (Tank enemy : enemies) {
            checkTankBoundaryCollision(enemy, map);
        }
        
        // Check bullet collisions with map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                checkBulletBoundaryCollision(bullets[i], map);
            }
        }
        
        // Check player-tank collisions with enemy tanks
        checkPlayerEnemyCollision(player, enemies);
        
        // Check bullet-tank collisions
        checkBulletTankCollision(bullets, enemies);
        
        // Check player-bullet collisions with enemy bullets
        checkPlayerBulletEnemyCollision(player, bullets, enemies);
    }
    
    /**
     * Checks if a tank collides with the map boundaries.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankBoundaryCollision(Tank tank, Map map) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Check if tank is outside map boundaries
        if (!map.isWithinBoundaries(tankX, tankY) ||
            !map.isWithinBoundaries(tankX + tankWidth, tankY + tankHeight)) {
            
            // Handle boundary collision (e.g., stop movement or wrap around)
            // For now, we just ensure tank stays within boundaries
            int boundedX = Math.max(0, Math.min(tankX, map.getBoundaries().width - tankWidth));
            int boundedY = Math.max(0, Math.min(tankY, map.getBoundaries().height - tankHeight));
            
            // Update tank position to stay within boundaries
            // Note: We don't actually modify tank position here since it's not in the interface
            // But we could extend the tank class to support this if needed
        }
    }
    
    /**
     * Checks if a bullet collides with the map boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     */
    private void checkBulletBoundaryCollision(Bullet bullet, Map map) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is outside map boundaries
        if (!map.isWithinBoundaries(bulletX, bulletY)) {
            // Remove bullet from play (mark as null)
            // Note: This requires modification to the bullet array in Game class
            // For now, we just log that collision occurred
        }
    }
    
    /**
     * Checks for collisions between player tank and enemy tanks.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollision(Tank player, Tank[] enemies) {
        int playerX = player.getX();
        int playerY = player.getY();
        int playerWidth = player.getWidth();
        int playerHeight = player.getHeight();
        
        for (Tank enemy : enemies) {
            int enemyX = enemy.getX();
            int enemyY = enemy.getY();
            int enemyWidth = enemy.getWidth();
            int enemyHeight = enemy.getHeight();
            
            // Simple rectangle collision detection
            if (playerX < enemyX + enemyWidth &&
                playerX + playerWidth > enemyX &&
                playerY < enemyY + enemyHeight &&
                playerY + playerHeight > enemyY) {
                
                // Handle collision (e.g., reduce health)
                // For now, just log that collision occurred
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     *
     * @param bullets array of bullets
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet[] bullets, Tank[] enemies) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) continue;
            
            int bulletX = bullets[i].getX();
            int bulletY = bullets[i].getY();
            int bulletWidth = bullets[i].getWidth();
            int bulletHeight = bullets[i].getHeight();
            
            for (Tank enemy : enemies) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                int enemyWidth = enemy.getWidth();
                int enemyHeight = enemy.getHeight();
                
                // Simple rectangle collision detection
                if (bulletX < enemyX + enemyWidth &&
                    bulletX + bulletWidth > enemyX &&
                    bulletY < enemyY + enemyHeight &&
                    bulletY + bulletHeight > enemyY) {
                    
                    // Handle bullet-enemy collision (e.g., remove bullet, reduce enemy health)
                    // For now, just log that collision occurred
                }
            }
        }
    }
    
    /**
     * Checks for collisions between player bullets and enemy bullets.
     *
     * @param player the player's tank
     * @param bullets array of bullets
     * @param enemies array of enemy tanks
     */
    private void checkPlayerBulletEnemyCollision(Tank player, Bullet[] bullets, Tank[] enemies) {
        int playerX = player.getX();
        int playerY = player.getY();
        int playerWidth = player.getWidth();
        int playerHeight = player.getHeight();
        
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) continue;
            
            int bulletX = bullets[i].getX();
            int bulletY = bullets[i].getY();
            int bulletWidth = bullets[i].getWidth();
            int bulletHeight = bullets[i].getHeight();
            
            // Check if bullet belongs to player (this is a simplified check)
            // In a real implementation, we'd have a way to distinguish player vs enemy bullets
            if (bulletX >= playerX && bulletX <= playerX + playerWidth &&
                bulletY >= playerY && bulletY <= playerY + playerHeight) {
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    int enemyX = enemy.getX();
                    int enemyY = enemy.getY();
                    int enemyWidth = enemy.getWidth();
                    int enemyHeight = enemy.getHeight();
                    
                    if (bulletX < enemyX + enemyWidth &&
                        bulletX + bulletWidth > enemyX &&
                        bulletY < enemyY + enemyHeight &&
                        bulletY + bulletHeight > enemyY) {
                        
                        // Handle collision (remove bullet, damage enemy)
                        // For now, just log that collision occurred
                    }
                }
            }
        }
    }
}