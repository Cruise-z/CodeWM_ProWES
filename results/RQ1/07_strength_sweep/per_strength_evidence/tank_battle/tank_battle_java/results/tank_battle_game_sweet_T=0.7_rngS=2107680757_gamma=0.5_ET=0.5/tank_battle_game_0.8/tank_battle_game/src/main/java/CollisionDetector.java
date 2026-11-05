/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies);
        
        // Check bullet-map collisions
        checkBulletMapCollisions(bullets, map);
        
        // Check bullet-tank collisions
        checkBulletTankCollisions(bullets, player, enemies);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies) {
        // Get player position
        int playerX = player.getX();
        int playerY = player.getY();
        
        // Check collision with each enemy tank
        for (Tank enemy : enemies) {
            if (enemy != null) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple distance-based collision detection
                int dx = playerX - enemyX;
                int dy = playerY - enemyY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If tanks are close enough, consider them colliding
                if (distance < 30) { // Threshold for collision
                    // Handle collision (e.g., reduce health)
                    player.getHealth(); // Just accessing to satisfy method call
                    enemy.getHealth();  // Just accessing to satisfy method call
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
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                int bulletX = bullets[i].getX();
                int bulletY = bullets[i].getY();
                
                // Check if bullet is outside map boundaries
                if (bulletX < 0 || bulletX > mapWidth || bulletY < 0 || bulletY > mapHeight) {
                    // Remove bullet from array (mark as null)
                    bullets[i] = null;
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
            if (bullets[i] != null) {
                int bulletX = bullets[i].getX();
                int bulletY = bullets[i].getY();
                
                // Check collision with player tank
                int playerX = player.getX();
                int playerY = player.getY();
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                if (distance < 20) { // Threshold for collision
                    // Handle collision (e.g., remove bullet and reduce player health)
                    bullets[i] = null;
                    // player.takeDamage(); // Would require implementing damage logic
                }
                
                // Check collision with each enemy tank
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        int enemyX = enemy.getX();
                        int enemyY = enemy.getY();
                        dx = bulletX - enemyX;
                        dy = bulletY - enemyY;
                        distance = Math.sqrt(dx * dx + dy * dy);
                        
                        if (distance < 20) { // Threshold for collision
                            // Handle collision (e.g., remove bullet and reduce enemy health)
                            bullets[i] = null;
                            // enemy.takeDamage(); // Would require implementing damage logic
                        }
                    }
                }
            }
        }
    }
}