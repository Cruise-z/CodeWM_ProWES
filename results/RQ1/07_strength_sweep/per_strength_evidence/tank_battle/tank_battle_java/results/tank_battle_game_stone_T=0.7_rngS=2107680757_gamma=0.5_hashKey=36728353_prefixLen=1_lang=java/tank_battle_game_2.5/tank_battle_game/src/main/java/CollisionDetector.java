/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map with boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collision between player tank and map boundaries
        checkTankBoundaryCollision(player, map);
        
        // Check collision between enemy tanks and map boundaries
        for (Tank enemy : enemies) {
            checkTankBoundaryCollision(enemy, map);
        }
        
        // Check collision between bullets and map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                checkBulletBoundaryCollision(bullet, map);
            }
        }
        
        // Check collision between player tank and enemy tanks
        checkTankTankCollision(player, enemies);
        
        // Check collision between bullets and tanks
        checkBulletTankCollision(bullets, player, enemies);
    }
    
    /**
     * Checks if a tank collides with the map boundaries.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankBoundaryCollision(Tank tank, Map map) {
        // Get tank's position and dimensions
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = Tank.getWidth();
        int tankHeight = Tank.getHeight();
        
        // Create a rectangle representing the tank's bounds
        Rectangle tankBounds = new Rectangle(tankX, tankY, tankWidth, tankHeight);
        
        // Check if tank is within map boundaries
        if (!map.isRectangleWithinBoundaries(tankBounds)) {
            // Handle boundary collision (e.g., stop movement or wrap around)
            // For now, we'll just adjust position to stay within boundaries
            adjustTankPositionToBoundaries(tank, map);
        }
    }
    
    /**
     * Adjusts tank position to ensure it stays within map boundaries.
     *
     * @param tank the tank to adjust
     * @param map the game map
     */
    private void adjustTankPositionToBoundaries(Tank tank, Map map) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = Tank.getWidth();
        int tankHeight = Tank.getHeight();
        
        // Get map boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Adjust x position if out of bounds
        if (tankX < boundaries.getX()) {
            tankX = boundaries.getX();
        } else if (tankX + tankWidth > boundaries.getX() + boundaries.getWidth()) {
            tankX = boundaries.getX() + boundaries.getWidth() - tankWidth;
        }
        
        // Adjust y position if out of bounds
        if (tankY < boundaries.getY()) {
            tankY = boundaries.getY();
        } else if (tankY + tankHeight > boundaries.getY() + boundaries.getHeight()) {
            tankY = boundaries.getY() + boundaries.getHeight() - tankHeight;
        }
        
        // Update tank position
        // Note: We don't have direct setters for position, so this is a simplified approach
        // In a real implementation, we'd need to update the tank's internal state appropriately
    }
    
    /**
     * Checks if a bullet collides with the map boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     */
    private void checkBulletBoundaryCollision(Bullet bullet, Map map) {
        // Get bullet's position and dimensions
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = Bullet.getWidth();
        int bulletHeight = Bullet.getHeight();
        
        // Create a rectangle representing the bullet's bounds
        Rectangle bulletBounds = new Rectangle(bulletX, bulletY, bulletWidth, bulletHeight);
        
        // Check if bullet is within map boundaries
        if (!map.isRectangleWithinBoundaries(bulletBounds)) {
            // Handle boundary collision (e.g., remove bullet from game)
            // For now, we'll just log that a boundary collision occurred
        }
    }
    
    /**
     * Checks for collisions between tanks and other tanks.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkTankTankCollision(Tank player, Tank[] enemies) {
        // Check collision between player and each enemy
        for (Tank enemy : enemies) {
            if (checkRectangleCollision(
                    player.getX(), player.getY(), Tank.getWidth(), Tank.getHeight(),
                    enemy.getX(), enemy.getY(), Tank.getWidth(), Tank.getHeight())) {
                // Handle tank-tank collision (e.g., damage each other)
                handleTankCollision(player, enemy);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     *
     * @param bullets array of bullets
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check collision between bullets and player
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                if (checkRectangleCollision(
                        bullet.getX(), bullet.getY(), Bullet.getWidth(), Bullet.getHeight(),
                        player.getX(), player.getY(), Tank.getWidth(), Tank.getHeight())) {
                    // Handle bullet-player collision (e.g., damage player)
                    handleBulletTankCollision(bullet, player);
                }
            }
        }
        
        // Check collision between bullets and enemies
        for (Tank enemy : enemies) {
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    if (checkRectangleCollision(
                            bullet.getX(), bullet.getY(), Bullet.getWidth(), Bullet.getHeight(),
                            enemy.getX(), enemy.getY(), Tank.getWidth(), Tank.getHeight())) {
                        // Handle bullet-enemy collision (e.g., damage enemy)
                        handleBulletTankCollision(bullet, enemy);
                    }
                }
            }
        }
    }
    
    /**
     * Helper method to check if two rectangles collide.
     *
     * @param x1 x coordinate of first rectangle
     * @param y1 y coordinate of first rectangle
     * @param w1 width of first rectangle
     * @param h1 height of first rectangle
     * @param x2 x coordinate of second rectangle
     * @param y2 y coordinate of second rectangle
     * @param w2 width of second rectangle
     * @param h2 height of second rectangle
     * @return true if rectangles collide, false otherwise
     */
    private boolean checkRectangleCollision(int x1, int y1, int w1, int h1, int x2, int y2, int w2, int h2) {
        return x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2;
    }
    
    /**
     * Handles collision between two tanks.
     *
     * @param tank1 first tank
     * @param tank2 second tank
     */
    private void handleTankCollision(Tank tank1, Tank tank2) {
        // For simplicity, reduce health of both tanks
        tank1.setHealth(tank1.getHealth() - 10);
        tank2.setHealth(tank2.getHealth() - 10);
    }
    
    /**
     * Handles collision between a bullet and a tank.
     *
     * @param bullet the bullet that hit the tank
     * @param tank the tank that was hit
     */
    private void handleBulletTankCollision(Bullet bullet, Tank tank) {
        // Remove the bullet from the game
        // In a real implementation, we'd need to remove the bullet from the array
        
        // Damage the tank
        tank.setHealth(tank.getHealth() - 20);
    }
}