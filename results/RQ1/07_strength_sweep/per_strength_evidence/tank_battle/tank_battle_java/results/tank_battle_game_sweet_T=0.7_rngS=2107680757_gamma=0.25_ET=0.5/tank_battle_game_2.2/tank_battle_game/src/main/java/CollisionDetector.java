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
        
        // Check player tank collisions
        checkTankBoundaries(player, boundaries);
        
        // Check enemy tank collisions
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaries(enemy, boundaries);
            }
        }
        
        // Check bullet collisions
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check bullet boundaries
                checkBulletBoundaries(bullet, boundaries);
                
                // Check bullet-tank collisions
                checkBulletTankCollisions(bullet, player, enemies);
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     *
     * @param tank the tank to check
     * @param boundaries the map boundaries
     */
    private void checkTankBoundaries(Tank tank, Map.Rectangle boundaries) {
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
    private void checkBulletBoundaries(Bullet bullet, Map.Rectangle boundaries) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Remove bullet if it goes off-screen
        if (bulletY + bulletHeight < boundaries.getY() || 
            bulletY > boundaries.getY() + boundaries.getHeight() ||
            bulletX + bulletWidth < boundaries.getX() || 
            bulletX > boundaries.getX() + boundaries.getWidth()) {
            // In a real implementation, we would remove the bullet from the array
            // For now, we just mark it as invalid by setting its position outside the map
            bullet.setY(-100); // Move it off-screen
        }
    }
    
    /**
     * Checks collisions between a bullet and tanks (player and enemies).
     *
     * @param bullet the bullet to check
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet bullet, Tank player, Tank[] enemies) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Check collision with player tank
        if (checkCollision(bulletX, bulletY, bulletWidth, bulletHeight, 
                          player.getX(), player.getY(), 40, 40)) {
            player.setHealth(player.getHealth() - 10);
            bullet.setY(-100); // Mark bullet as invalid
        }
        
        // Check collision with enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && checkCollision(bulletX, bulletY, bulletWidth, bulletHeight, 
                                               enemy.getX(), enemy.getY(), 40, 40)) {
                enemy.setHealth(enemy.getHealth() - 10);
                bullet.setY(-100); // Mark bullet as invalid
            }
        }
    }
    
    /**
     * Helper method to check if two rectangles collide.
     *
     * @param x1 x-coordinate of first rectangle
     * @param y1 y-coordinate of first rectangle
     * @param width1 width of first rectangle
     * @param height1 height of first rectangle
     * @param x2 x-coordinate of second rectangle
     * @param y2 y-coordinate of second rectangle
     * @param width2 width of second rectangle
     * @param height2 height of second rectangle
     * @return true if rectangles collide, false otherwise
     */
    private boolean checkCollision(int x1, int y1, int width1, int height1, 
                                  int x2, int y2, int width2, int height2) {
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
}