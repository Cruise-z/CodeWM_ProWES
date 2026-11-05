/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets and tanks.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks for collisions between bullets and both player and enemy tanks.
     * 
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map for boundary checking
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and player tank
        checkBulletTankCollisions(bullets, player);
        
        // Check collisions between bullets and enemy tanks
        checkBulletTankCollisions(bullets, enemies);
        
        // Check collisions between player tank and enemy tanks
        checkTankTankCollisions(player, enemies);
    }
    
    /**
     * Helper method to check collisions between bullets and tanks (player or enemies).
     * 
     * @param bullets Array of bullets to check
     * @param tanks Array of tanks to check against
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank[] tanks) {
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            for (Tank tank : tanks) {
                if (tank == null) {
                    continue;
                }
                
                if (isColliding(bullet, tank)) {
                    // Handle collision - reduce tank health
                    tank.setHealth(tank.getHealth() - 10);
                    
                    // Remove the bullet
                    removeBullet(bullet);
                }
            }
        }
    }
    
    /**
     * Helper method to check collisions between bullets and a single tank.
     * 
     * @param bullets Array of bullets to check
     * @param tank The tank to check against
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank tank) {
        if (tank == null) {
            return;
        }
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            if (isColliding(bullet, tank)) {
                // Handle collision - reduce tank health
                tank.setHealth(tank.getHealth() - 10);
                
                // Remove the bullet
                removeBullet(bullet);
            }
        }
    }
    
    /**
     * Helper method to check collisions between player tank and enemy tanks.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     */
    private void checkTankTankCollisions(Tank player, Tank[] enemies) {
        if (player == null) {
            return;
        }
        
        for (Tank enemy : enemies) {
            if (enemy == null) {
                continue;
            }
            
            if (isColliding(player, enemy)) {
                // Handle collision - reduce both tanks' health
                player.setHealth(player.getHealth() - 5);
                enemy.setHealth(enemy.getHealth() - 5);
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        // Assuming tank is represented by a simple square around its center
        int tankHalfSize = 20; // Half size of tank for collision detection
        int bulletHalfSize = 5; // Half size of bullet for collision detection
        
        int tankCenterX = tank.getX();
        int tankCenterY = tank.getY();
        int bulletCenterX = bullet.getX();
        int bulletCenterY = bullet.getY();
        
        // Calculate distance between centers
        int dx = Math.abs(tankCenterX - bulletCenterX);
        int dy = Math.abs(tankCenterY - bulletCenterY);
        
        // Check if the distance is less than the sum of half sizes
        return dx < (tankHalfSize + bulletHalfSize) && dy < (tankHalfSize + bulletHalfSize);
    }
    
    /**
     * Removes a bullet from the game by setting it to null.
     * 
     * @param bullet The bullet to remove
     */
    private void removeBullet(Bullet bullet) {
        // Since we don't have direct access to the bullets array,
        // this is a placeholder for the actual removal mechanism
        // In a full implementation, this would need to be handled by the calling method
    }
}