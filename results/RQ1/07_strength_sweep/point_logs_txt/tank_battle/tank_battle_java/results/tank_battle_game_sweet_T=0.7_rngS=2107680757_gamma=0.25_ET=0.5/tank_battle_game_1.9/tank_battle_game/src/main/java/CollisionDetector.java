/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check player tank collisions with map boundaries
        checkTankBoundaryCollision(player, boundaries);
        
        // Check enemy tanks collisions with map boundaries
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollision(enemy, boundaries);
            }
        }
        
        // Check bullet collisions with map boundaries and tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check bullet collision with map boundaries
                checkBulletBoundaryCollision(bullet, boundaries);
                
                // Check bullet collision with player tank
                checkBulletTankCollision(bullet, player);
                
                // Check bullet collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        checkBulletTankCollision(bullet, enemy);
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     *
     * @param tank the tank to check
     * @param boundaries the map boundaries
     */
    private void checkTankBoundaryCollision(Tank tank, Map.Rectangle boundaries) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Assuming tank width is 40
        int tankHeight = 40; // Assuming tank height is 40
        
        // Check left boundary
        if (tankX < boundaries.getX()) {
            tank.setX(boundaries.getX());
        }
        
        // Check right boundary
        if (tankX + tankWidth > boundaries.getX() + boundaries.getWidth()) {
            tank.setX(boundaries.getX() + boundaries.getWidth() - tankWidth);
        }
        
        // Check top boundary
        if (tankY < boundaries.getY()) {
            tank.setY(boundaries.getY());
        }
        
        // Check bottom boundary
        if (tankY + tankHeight > boundaries.getY() + boundaries.getHeight()) {
            tank.setY(boundaries.getY() + boundaries.getHeight() - tankHeight);
        }
    }
    
    /**
     * Checks if a bullet collides with map boundaries.
     *
     * @param bullet the bullet to check
     * @param boundaries the map boundaries
     */
    private void checkBulletBoundaryCollision(Bullet bullet, Map.Rectangle boundaries) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Remove bullet if it goes out of bounds
        if (bulletX < boundaries.getX() || 
            bulletX + bulletWidth > boundaries.getX() + boundaries.getWidth() ||
            bulletY < boundaries.getY() || 
            bulletY + bulletHeight > boundaries.getY() + boundaries.getHeight()) {
            // In a real implementation, we would remove the bullet from the array
            // For now, we just mark it as invalid by setting its position outside the map
            bullet.setX(-100);
            bullet.setY(-100);
        }
    }
    
    /**
     * Checks if a bullet collides with a tank.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     */
    private void checkBulletTankCollision(Bullet bullet, Tank tank) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Assuming tank width is 40
        int tankHeight = 40; // Assuming tank height is 40
        
        // Simple rectangle collision detection
        if (bulletX < tankX + tankWidth &&
            bulletX + bulletWidth > tankX &&
            bulletY < tankY + tankHeight &&
            bulletY + bulletHeight > tankY) {
            
            // Reduce tank health
            tank.setHealth(tank.getHealth() - 10);
            
            // Mark bullet as invalid (remove it)
            bullet.setX(-100);
            bullet.setY(-100);
        }
    }
}