/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for determining when collisions occur.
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
        // Check player collisions with bullets
        checkPlayerBulletCollisions(player, bullets, map);
        
        // Check enemy collisions with bullets
        checkEnemyBulletCollisions(enemies, bullets, map);
        
        // Check player collisions with enemies
        checkPlayerEnemyCollisions(player, enemies);
    }
    
    /**
     * Checks for collisions between player tank and bullets.
     * 
     * @param player the player tank
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkPlayerBulletCollisions(Tank player, Bullet[] bullets, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is within map boundaries
                if (map.isWithinBounds(bullet.getX(), bullet.getY())) {
                    // Simple distance-based collision detection
                    int playerX = player.getX();
                    int playerY = player.getY();
                    int bulletX = bullet.getX();
                    int bulletY = bullet.getY();
                    
                    // Calculate distance squared to avoid sqrt calculation
                    int dx = playerX - bulletX;
                    int dy = playerY - bulletY;
                    int distanceSquared = dx * dx + dy * dy;
                    
                    // Assume collision radius of 20 units for simplicity
                    int collisionRadius = 20;
                    int collisionRadiusSquared = collisionRadius * collisionRadius;
                    
                    if (distanceSquared <= collisionRadiusSquared) {
                        // Player takes damage
                        player.takeDamage(10);
                    }
                } else {
                    // Remove bullet if it goes out of bounds
                    // This would require a mechanism to remove bullets from the array
                    // For now, we just skip it
                }
            }
        }
    }
    
    /**
     * Checks for collisions between enemy tanks and bullets.
     * 
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkEnemyBulletCollisions(Tank[] enemies, Bullet[] bullets, Map map) {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                for (Bullet bullet : bullets) {
                    if (bullet != null) {
                        // Check if bullet is within map boundaries
                        if (map.isWithinBounds(bullet.getX(), bullet.getY())) {
                            // Simple distance-based collision detection
                            int enemyX = enemy.getX();
                            int enemyY = enemy.getY();
                            int bulletX = bullet.getX();
                            int bulletY = bullet.getY();
                            
                            // Calculate distance squared to avoid sqrt calculation
                            int dx = enemyX - bulletX;
                            int dy = enemyY - bulletY;
                            int distanceSquared = dx * dx + dy * dy;
                            
                            // Assume collision radius of 20 units for simplicity
                            int collisionRadius = 20;
                            int collisionRadiusSquared = collisionRadius * collisionRadius;
                            
                            if (distanceSquared <= collisionRadiusSquared) {
                                // Enemy takes damage
                                enemy.takeDamage(10);
                            }
                        } else {
                            // Remove bullet if it goes out of bounds
                            // This would require a mechanism to remove bullets from the array
                            // For now, we just skip it
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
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
                
                // Assume collision radius of 20 units for simplicity
                int collisionRadius = 20;
                int collisionRadiusSquared = collisionRadius * collisionRadius;
                
                if (distanceSquared <= collisionRadiusSquared) {
                    // Both tanks take damage
                    player.takeDamage(5);
                    enemy.takeDamage(5);
                }
            }
        }
    }
}