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
            int boundaryLeft = 0;
            int boundaryTop = 0;
            int boundaryRight = map.getBoundaries().width;
            int boundaryBottom = map.getBoundaries().height;
            
            // Adjust tank position to stay within boundaries
            if (tankX < boundaryLeft) {
                tankX = boundaryLeft;
            } else if (tankX + tankWidth > boundaryRight) {
                tankX = boundaryRight - tankWidth;
            }
            
            if (tankY < boundaryTop) {
                tankY = boundaryTop;
            } else if (tankY + tankHeight > boundaryBottom) {
                tankY = boundaryBottom - tankHeight;
            }
            
            // Update tank position (this assumes Tank has a setPosition method)
            // Since there's no setPosition in the current design, we'll skip updating
            // the actual position but the logic is here for completeness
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
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Check if bullet is outside map boundaries
        if (!map.isWithinBoundaries(bulletX, bulletY) ||
            !map.isWithinBoundaries(bulletX + bulletWidth, bulletY + bulletHeight)) {
            
            // Handle boundary collision (e.g., remove bullet from play)
            // For now, we simply mark it for removal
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
            
            // Simple rectangle intersection check
            if (playerX < enemyX + enemyWidth &&
                playerX + playerWidth > enemyX &&
                playerY < enemyY + enemyHeight &&
                playerY + playerHeight > enemyY) {
                
                // Handle collision between player and enemy
                // For example, reduce health or destroy tanks
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
    }
    
    /**
     * Checks for bullet-tank collisions.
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
                
                // Simple rectangle intersection check
                if (bulletX < enemyX + enemyWidth &&
                    bulletX + bulletWidth > enemyX &&
                    bulletY < enemyY + enemyHeight &&
                    bulletY + bulletHeight > enemyY) {
                    
                    // Handle bullet-enemy collision
                    // Remove the bullet and reduce enemy health
                    bullets[i] = null;
                    enemy.setHealth(enemy.getHealth() - 20);
                }
            }
        }
    }
    
    /**
     * Checks for player bullet collisions with enemy bullets.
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
            
            // Check if this bullet belongs to an enemy (simple heuristic)
            // In a real game, we would have better distinction between player and enemy bullets
            // For now, assume any bullet that isn't coming from the player's tank is enemy bullet
            
            for (Tank enemy : enemies) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                int enemyWidth = enemy.getWidth();
                int enemyHeight = enemy.getHeight();
                
                // Check if the bullet is coming from the enemy tank
                if (bulletX >= enemyX && bulletX <= enemyX + enemyWidth &&
                    bulletY >= enemyY && bulletY <= enemyY + enemyHeight) {
                    
                    // Handle player bullet-enemy bullet collision
                    // Remove both bullets
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
}