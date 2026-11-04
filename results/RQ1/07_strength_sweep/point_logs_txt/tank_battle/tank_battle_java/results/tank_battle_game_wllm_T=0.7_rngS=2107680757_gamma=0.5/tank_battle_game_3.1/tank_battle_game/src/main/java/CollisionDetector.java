/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player collisions with enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check player collisions with map boundaries
        checkPlayerMapCollisions(player, map);
        
        // Check bullet collisions with enemies and map boundaries
        checkBulletCollisions(bullets, enemies, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        if (player == null || player.isDestroyed()) {
            return;
        }
        
        for (Tank enemy : enemies) {
            if (enemy != null && !enemy.isDestroyed()) {
                // Simple collision detection - if tanks occupy the same position
                if (player.getX() == enemy.getX() && player.getY() == enemy.getY()) {
                    player.takeDamage(10);
                    enemy.takeDamage(10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between the player tank and map boundaries.
     * 
     * @param player the player tank
     * @param map the game map
     */
    private void checkPlayerMapCollisions(Tank player, Map map) {
        if (player == null || player.isDestroyed()) {
            return;
        }
        
        int playerX = player.getX();
        int playerY = player.getY();
        
        // Check if player is outside map boundaries
        if (!map.isInBounds(playerX, playerY)) {
            player.takeDamage(5); // Player takes damage when going out of bounds
        }
    }
    
    /**
     * Checks for collisions between bullets and game entities.
     * 
     * @param bullets array of bullets
     * @param enemies array of enemy tanks
     * @param map the game map
     */
    private void checkBulletCollisions(Bullet[] bullets, Tank[] enemies, Map map) {
        if (bullets == null) {
            return;
        }
        
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemies
            for (Tank enemy : enemies) {
                if (enemy != null && !enemy.isDestroyed()) {
                    // Simple collision detection - if bullet and enemy occupy the same position
                    if (bulletX == enemy.getX() && bulletY == enemy.getY()) {
                        enemy.takeDamage(20); // Enemy takes damage from bullet
                        bullets[i] = null; // Remove bullet on hit
                        break;
                    }
                }
            }
        }
    }
}