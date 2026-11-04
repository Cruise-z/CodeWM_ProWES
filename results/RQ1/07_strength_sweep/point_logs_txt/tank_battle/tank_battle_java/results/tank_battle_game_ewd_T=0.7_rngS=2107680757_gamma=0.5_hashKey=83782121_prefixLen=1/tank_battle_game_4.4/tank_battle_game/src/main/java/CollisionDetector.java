/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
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
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        if (player == null) return;
        
        // Get player's bounding rectangle
        java.awt.Rectangle playerRect = new java.awt.Rectangle(
            player.getX(), 
            player.getY(), 
            player.getWidth(), 
            player.getHeight()
        );
        
        // Check collision with each enemy
        for (Tank enemy : enemies) {
            if (enemy == null) continue;
            
            // Get enemy's bounding rectangle
            java.awt.Rectangle enemyRect = new java.awt.Rectangle(
                enemy.getX(), 
                enemy.getY(), 
                enemy.getWidth(), 
                enemy.getHeight()
            );
            
            // If rectangles intersect, there's a collision
            if (playerRect.intersects(enemyRect)) {
                // Handle collision (e.g., reduce health)
                handleTankCollision(player, enemy);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks (both player and enemies).
     * 
     * @param bullets array of active bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        if (player == null) return;
        
        // Get player's bounding rectangle
        java.awt.Rectangle playerRect = new java.awt.Rectangle(
            player.getX(), 
            player.getY(), 
            player.getWidth(), 
            player.getHeight()
        );
        
        // Check each bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Get bullet's bounding rectangle
            java.awt.Rectangle bulletRect = new java.awt.Rectangle(
                bullet.getX(), 
                bullet.getY(), 
                bullet.getWidth(), 
                bullet.getHeight()
            );
            
            // Check collision with player
            if (bulletRect.intersects(playerRect)) {
                // Handle hit on player
                handleBulletHit(bullet, player);
                continue; // Bullet is destroyed after hit
            }
            
            // Check collision with each enemy
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                // Get enemy's bounding rectangle
                java.awt.Rectangle enemyRect = new java.awt.Rectangle(
                    enemy.getX(), 
                    enemy.getY(), 
                    enemy.getWidth(), 
                    enemy.getHeight()
                );
                
                // If bullet hits enemy, destroy both
                if (bulletRect.intersects(enemyRect)) {
                    handleBulletHit(bullet, enemy);
                    break; // Bullet is destroyed after hit
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * 
     * @param bullets array of active bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        if (map == null) return;
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check each bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Get bullet's bounding rectangle
            java.awt.Rectangle bulletRect = new java.awt.Rectangle(
                bullet.getX(), 
                bullet.getY(), 
                bullet.getWidth(), 
                bullet.getHeight()
            );
            
            // If bullet is outside map bounds, remove it
            if (!mapBounds.contains(bulletRect)) {
                // Mark bullet for removal
                // In a real implementation, this would involve removing from array or marking as inactive
                // For simplicity in this context, we just note the collision
            }
        }
    }
    
    /**
     * Handles collision between two tanks (e.g., reducing health).
     * 
     * @param tank1 first tank
     * @param tank2 second tank
     */
    private void handleTankCollision(Tank tank1, Tank tank2) {
        // For simplicity in this basic implementation, we don't change tank health
        // In a full game, this would reduce health or cause other effects
    }
    
    /**
     * Handles when a bullet hits a tank (e.g., reducing tank health).
     * 
     * @param bullet the bullet that caused the hit
     * @param tank the tank that was hit
     */
    private void handleBulletHit(Bullet bullet, Tank tank) {
        if (tank == null) return;
        
        // For simplicity in this basic implementation, we don't change tank health
        // In a full game, this would reduce tank health or cause other effects
    }
}