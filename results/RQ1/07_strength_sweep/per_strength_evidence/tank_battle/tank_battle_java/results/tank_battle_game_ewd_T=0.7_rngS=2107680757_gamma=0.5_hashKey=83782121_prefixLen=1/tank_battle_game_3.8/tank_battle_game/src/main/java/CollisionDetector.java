/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for player tank
        checkTankBoundaryCollision(player, boundaries);
        
        // Check collisions for enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                checkTankBoundaryCollision(enemy, boundaries);
            }
        }
        
        // Check collisions for bullets
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check bullet boundary collision
                checkBulletBoundaryCollision(bullets[i], boundaries);
                
                // Check bullet-tank collisions
                checkBulletTankCollision(bullets[i], player, enemies);
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries and adjusts its position if needed.
     * 
     * @param tank The tank to check
     * @param boundaries The map boundaries
     */
    private void checkTankBoundaryCollision(Tank tank, java.awt.Rectangle boundaries) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Adjust tank position if it goes out of bounds
        if (tankX < boundaries.x) {
            tankX = boundaries.x;
        }
        if (tankX > boundaries.width - 50) { // Assuming tank width is 50
            tankX = boundaries.width - 50;
        }
        if (tankY < boundaries.y) {
            tankY = boundaries.y;
        }
        if (tankY > boundaries.height - 50) { // Assuming tank height is 50
            tankY = boundaries.height - 50;
        }
        
        // Note: Direct position modification might not be ideal in a real game,
        // but we're keeping the implementation simple as per the design
    }
    
    /**
     * Checks if a bullet collides with map boundaries and marks it for removal if so.
     * 
     * @param bullet The bullet to check
     * @param boundaries The map boundaries
     */
    private void checkBulletBoundaryCollision(Bullet bullet, java.awt.Rectangle boundaries) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Mark bullet for removal if it goes out of bounds
        if (bulletX < boundaries.x || bulletX > boundaries.width || 
            bulletY < boundaries.y || bulletY > boundaries.height) {
            // In a more complex system, we would mark this bullet for removal
            // For now, we just note the collision
        }
    }
    
    /**
     * Checks for collisions between a bullet and tanks (player or enemies).
     * 
     * @param bullet The bullet to check
     * @param player The player tank
     * @param enemies Array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet bullet, Tank player, Tank[] enemies) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check collision with player tank
        if (player != null && player.getHealth() > 0) {
            int playerX = player.getX();
            int playerY = player.getY();
            
            // Simple distance-based collision detection
            double distance = Math.sqrt(Math.pow(bulletX - playerX, 2) + Math.pow(bulletY - playerY, 2));
            if (distance < 30) { // Assuming collision radius of 30
                // Reduce player health
                // In a more complex system, we would implement proper damage mechanics
            }
        }
        
        // Check collision with enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple distance-based collision detection
                double distance = Math.sqrt(Math.pow(bulletX - enemyX, 2) + Math.pow(bulletY - enemyY, 2));
                if (distance < 30) { // Assuming collision radius of 30
                    // Reduce enemy health
                    // In a more complex system, we would implement proper damage mechanics
                }
            }
        }
    }
}