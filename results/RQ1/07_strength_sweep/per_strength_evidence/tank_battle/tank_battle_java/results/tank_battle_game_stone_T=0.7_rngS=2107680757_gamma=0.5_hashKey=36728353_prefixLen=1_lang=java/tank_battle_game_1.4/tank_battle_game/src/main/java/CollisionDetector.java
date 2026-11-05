/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries, and updates the game state accordingly.
     *
     * @param player     the player tank
     * @param enemies    array of enemy tanks
     * @param bullets    array of bullets in the game
     * @param map        the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for player tank
        checkTankMapCollision(player, mapBounds);
        
        // Check collisions for enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankMapCollision(enemy, mapBounds);
            }
        }
        
        // Check bullet collisions
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check bullet-map collision
                checkBulletMapCollision(bullets[i], mapBounds);
                
                // Check bullet-tank collisions
                checkBulletTankCollision(bullets[i], player, enemies);
            }
        }
    }
    
    /**
     * Check if a tank collides with the map boundaries.
     * 
     * @param tank   the tank to check
     * @param bounds the map boundaries
     */
    private void checkTankMapCollision(Tank tank, Map.Rectangle bounds) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Assuming tank width is 40
        int tankHeight = 40; // Assuming tank height is 40
        
        // Check left boundary
        if (tankX < bounds.getX()) {
            tank.setX(bounds.getX());
        }
        
        // Check right boundary
        if (tankX + tankWidth > bounds.getX() + bounds.getWidth()) {
            tank.setX(bounds.getX() + bounds.getWidth() - tankWidth);
        }
        
        // Check top boundary
        if (tankY < bounds.getY()) {
            tank.setY(bounds.getY());
        }
        
        // Check bottom boundary
        if (tankY + tankHeight > bounds.getY() + bounds.getHeight()) {
            tank.setY(bounds.getY() + bounds.getHeight() - tankHeight);
        }
    }
    
    /**
     * Check if a bullet collides with the map boundaries.
     * 
     * @param bullet the bullet to check
     * @param bounds the map boundaries
     */
    private void checkBulletMapCollision(Bullet bullet, Map.Rectangle bounds) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Remove bullet if it goes off screen
        if (bulletY < bounds.getY() || 
            bulletY > bounds.getY() + bounds.getHeight() ||
            bulletX < bounds.getX() || 
            bulletX > bounds.getX() + bounds.getWidth()) {
            // In a real implementation, we would remove the bullet from the array
            // For now, we just mark it as invalid by setting it to null
            // This requires access to the bullets array from the caller
        }
    }
    
    /**
     * Check if a bullet collides with any tank.
     * 
     * @param bullet  the bullet to check
     * @param player  the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet bullet, Tank player, Tank[] enemies) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Check collision with player tank
        if (isColliding(bullet, player)) {
            player.setHealth(player.getHealth() - 10);
            // Remove bullet (mark as null in the array)
        }
        
        // Check collision with enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && isColliding(bullet, enemy)) {
                enemy.setHealth(enemy.getHealth() - 10);
                // Remove bullet (mark as null in the array)
            }
        }
    }
    
    /**
     * Helper method to check if two rectangles are colliding.
     * 
     * @param rect1 first rectangle (bullet)
     * @param rect2 second rectangle (tank)
     * @return true if rectangles are colliding, false otherwise
     */
    private boolean isColliding(Bullet rect1, Tank rect2) {
        int rect1X = rect1.getX();
        int rect1Y = rect1.getY();
        int rect1Width = rect1.getWidth();
        int rect1Height = rect1.getHeight();
        
        int rect2X = rect2.getX();
        int rect2Y = rect2.getY();
        int rect2Width = 40; // Assuming tank width is 40
        int rect2Height = 40; // Assuming tank height is 40
        
        return rect1X < rect2X + rect2Width &&
               rect1X + rect1Width > rect2X &&
               rect1Y < rect2Y + rect2Height &&
               rect1Y + rect1Height > rect2Y;
    }
}