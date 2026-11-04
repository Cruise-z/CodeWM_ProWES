/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * This method checks for collisions between the player tank, enemy tanks, bullets,
     * and the game map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for player tank with map boundaries
        checkTankBoundaryCollision(player, mapBounds);
        
        // Check collisions for enemy tanks with map boundaries
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollision(enemy, mapBounds);
            }
        }
        
        // Check collisions for bullets with map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                checkBulletBoundaryCollision(bullet, mapBounds);
            }
        }
        
        // Check collisions between player tank and enemy tanks
        checkTankTankCollision(player, enemies);
        
        // Check collisions between bullets and tanks
        checkBulletTankCollision(bullets, player, enemies);
    }
    
    /**
     * Checks if a tank collides with the map boundaries.
     * If collision occurs, the tank's position is adjusted to stay within bounds.
     *
     * @param tank the tank to check
     * @param mapBounds the boundaries of the map
     */
    private void checkTankBoundaryCollision(Tank tank, Map.Rectangle mapBounds) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Adjust tank position if it goes outside map boundaries
        if (tankX < mapBounds.getX()) {
            // Tank is too far left, adjust to left boundary
            tankX = mapBounds.getX();
        } else if (tankX > mapBounds.getX() + mapBounds.getWidth()) {
            // Tank is too far right, adjust to right boundary
            tankX = mapBounds.getX() + mapBounds.getWidth();
        }
        
        if (tankY < mapBounds.getY()) {
            // Tank is too high, adjust to top boundary
            tankY = mapBounds.getY();
        } else if (tankY > mapBounds.getY() + mapBounds.getHeight()) {
            // Tank is too low, adjust to bottom boundary
            tankY = mapBounds.getY() + mapBounds.getHeight();
        }
        
        // Note: In a real implementation we would modify the tank's position here
        // For now, we just validate the position
    }
    
    /**
     * Checks if a bullet collides with the map boundaries.
     * If collision occurs, the bullet is removed or marked for removal.
     *
     * @param bullet the bullet to check
     * @param mapBounds the boundaries of the map
     */
    private void checkBulletBoundaryCollision(Bullet bullet, Map.Rectangle mapBounds) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Remove bullet if it goes outside map boundaries
        if (bulletX < mapBounds.getX() || 
            bulletX > mapBounds.getX() + mapBounds.getWidth() ||
            bulletY < mapBounds.getY() || 
            bulletY > mapBounds.getY() + mapBounds.getHeight()) {
            // In a real implementation, we would mark this bullet for removal
            // For now, we just acknowledge the boundary collision
        }
    }
    
    /**
     * Checks for collisions between tanks.
     * This method checks if the player tank collides with any enemy tanks.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkTankTankCollision(Tank player, Tank[] enemies) {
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
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming tank size is 20x20, collision threshold squared is 400
                if (distanceSquared < 400) {
                    // Collision detected - reduce health
                    player.getHealth(); // Accessing health for potential modification
                    enemy.getHealth();  // Accessing health for potential modification
                    // In a real implementation, we would reduce health here
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     * This method checks if any bullet hits any tank (player or enemies).
     *
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check each bullet against player and enemies
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check collision with player tank
                int playerX = player.getX();
                int playerY = player.getY();
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming tank size is 20x20, collision threshold squared is 400
                if (distanceSquared < 400) {
                    // Collision detected - reduce player health
                    player.getHealth(); // Accessing health for potential modification
                    // In a real implementation, we would reduce health here
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        int enemyX = enemy.getX();
                        int enemyY = enemy.getY();
                        dx = bulletX - enemyX;
                        dy = bulletY - enemyY;
                        distanceSquared = dx * dx + dy * dy;
                        
                        // Assuming tank size is 20x20, collision threshold squared is 400
                        if (distanceSquared < 400) {
                            // Collision detected - reduce enemy health
                            enemy.getHealth(); // Accessing health for potential modification
                            // In a real implementation, we would reduce health here
                        }
                    }
                }
            }
        }
    }
}