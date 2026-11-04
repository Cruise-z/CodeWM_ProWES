/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks and bullets.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player tank and enemy tanks
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(bullets, player, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * If a collision occurs, both tanks take damage.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        // Get player tank bounds
        java.awt.Rectangle playerBounds = new java.awt.Rectangle(
            player.getX(), 
            player.getY(), 
            player.getWidth(), 
            player.getHeight()
        );
        
        // Check collision with each enemy tank
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                // Get enemy tank bounds
                java.awt.Rectangle enemyBounds = new java.awt.Rectangle(
                    enemy.getX(), 
                    enemy.getY(), 
                    enemy.getWidth(), 
                    enemy.getHeight()
                );
                
                // Check if tanks collide
                if (playerBounds.intersects(enemyBounds)) {
                    // Both tanks take damage
                    player.setHealth(player.getHealth() - 10);
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     * When a bullet hits a tank, the tank takes damage and the bullet is deactivated.
     *
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            if (bullet != null && bullet.isActive()) {
                // Get bullet bounds
                java.awt.Rectangle bulletBounds = new java.awt.Rectangle(
                    bullet.getX(), 
                    bullet.getY(), 
                    bullet.getWidth(), 
                    bullet.getHeight()
                );
                
                // Check collision with player tank
                if (player.getHealth() > 0) {
                    java.awt.Rectangle playerBounds = new java.awt.Rectangle(
                        player.getX(), 
                        player.getY(), 
                        player.getWidth(), 
                        player.getHeight()
                    );
                    
                    if (bulletBounds.intersects(playerBounds)) {
                        // Player takes damage
                        player.setHealth(player.getHealth() - 10);
                        // Deactivate bullet
                        bullet.deactivate();
                        continue;
                    }
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        java.awt.Rectangle enemyBounds = new java.awt.Rectangle(
                            enemy.getX(), 
                            enemy.getY(), 
                            enemy.getWidth(), 
                            enemy.getHeight()
                        );
                        
                        if (bulletBounds.intersects(enemyBounds)) {
                            // Enemy takes damage
                            enemy.setHealth(enemy.getHealth() - 10);
                            // Deactivate bullet
                            bullet.deactivate();
                            break;
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * Bullets that hit the map boundaries are deactivated.
     *
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            if (bullet != null && bullet.isActive()) {
                // Check if bullet is outside map boundaries
                if (bullet.getX() < boundaries.getMinX() ||
                    bullet.getY() < boundaries.getMinY() ||
                    bullet.getX() > boundaries.getMaxX() ||
                    bullet.getY() > boundaries.getMaxY()) {
                    
                    // Deactivate bullet
                    bullet.deactivate();
                }
            }
        }
    }
}