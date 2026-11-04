/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collision between player tank and map boundaries
        checkTankMapCollision(player, map);
        
        // Check collision between enemy tanks and map boundaries
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankMapCollision(enemy, map);
            }
        }
        
        // Check collision between bullets and map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                checkBulletMapCollision(bullet, map);
            }
        }
        
        // Check collision between player tank and enemy tanks
        checkTankTankCollision(player, enemies);
        
        // Check collision between bullets and tanks
        checkBulletTankCollision(bullets, player, enemies);
    }
    
    /**
     * Check if a tank collides with map boundaries.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankMapCollision(Tank tank, Map map) {
        Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside map boundaries
        if (tankX < boundaries.x || tankX > boundaries.width || 
            tankY < boundaries.y || tankY > boundaries.height) {
            // Handle collision - reduce tank health or remove tank
            tank.setHealth(tank.getHealth() - 10);
        }
    }
    
    /**
     * Check if a bullet collides with map boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     */
    private void checkBulletMapCollision(Bullet bullet, Map map) {
        Rectangle boundaries = map.getBoundaries();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is outside map boundaries
        if (bulletX < boundaries.x || bulletX > boundaries.width || 
            bulletY < boundaries.y || bulletY > boundaries.height) {
            // Remove bullet when it goes out of bounds
            // In a real implementation, we would need to track bullet indices
        }
    }
    
    /**
     * Check collision between tanks.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkTankTankCollision(Tank player, Tank[] enemies) {
        // Check collision between player and each enemy
        for (Tank enemy : enemies) {
            if (enemy != null && player != null) {
                // Simple distance-based collision detection
                int playerX = player.getX();
                int playerY = player.getY();
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Calculate distance between tanks
                int dx = playerX - enemyX;
                int dy = playerY - enemyY;
                int distanceSquared = dx * dx + dy * dy;
                
                // If distance is less than threshold, consider it a collision
                if (distanceSquared < 100) { // Assuming collision threshold of 10 units
                    // Handle collision - reduce health
                    player.setHealth(player.getHealth() - 5);
                    enemy.setHealth(enemy.getHealth() - 5);
                }
            }
        }
    }
    
    /**
     * Check collision between bullets and tanks.
     *
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check collision between each bullet and tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check collision with player tank
                if (player != null) {
                    int playerX = player.getX();
                    int playerY = player.getY();
                    
                    // Simple distance-based collision detection
                    int dx = bulletX - playerX;
                    int dy = bulletY - playerY;
                    int distanceSquared = dx * dx + dy * dy;
                    
                    if (distanceSquared < 50) { // Assuming collision threshold of 5 units
                        // Handle collision - reduce player health
                        player.setHealth(player.getHealth() - 10);
                    }
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        int enemyX = enemy.getX();
                        int enemyY = enemy.getY();
                        
                        // Simple distance-based collision detection
                        int dx = bulletX - enemyX;
                        int dy = bulletY - enemyY;
                        int distanceSquared = dx * dx + dy * dy;
                        
                        if (distanceSquared < 50) { // Assuming collision threshold of 5 units
                            // Handle collision - reduce enemy health
                            enemy.setHealth(enemy.getHealth() - 10);
                        }
                    }
                }
            }
        }
    }
}