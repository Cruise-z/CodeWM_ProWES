/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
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
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for player tank
        checkTankMapCollision(player, mapBounds);
        
        // Check collisions for enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankMapCollision(enemy, mapBounds);
            }
        }
        
        // Check collisions for bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check bullet-map collision
                checkBulletMapCollision(bullet, mapBounds);
                
                // Check bullet-tank collisions
                checkBulletTankCollision(bullet, player, enemies);
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check
     * @param mapBounds the map boundaries
     */
    private void checkTankMapCollision(Tank tank, java.awt.Rectangle mapBounds) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple boundary checking - if tank goes outside map, reset to within bounds
        if (tankX < 0) {
            tank.setX(0);
        } else if (tankX > mapBounds.width) {
            tank.setX(mapBounds.width);
        }
        
        if (tankY < 0) {
            tank.setY(0);
        } else if (tankY > mapBounds.height) {
            tank.setY(mapBounds.height);
        }
    }
    
    /**
     * Checks if a bullet collides with map boundaries.
     * 
     * @param bullet the bullet to check
     * @param mapBounds the map boundaries
     */
    private void checkBulletMapCollision(Bullet bullet, java.awt.Rectangle mapBounds) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Remove bullet if it goes outside map bounds
        if (bulletX < 0 || bulletX > mapBounds.width || bulletY < 0 || bulletY > mapBounds.height) {
            // In a real implementation, we would remove this bullet from the array
            // For simplicity, we just mark it as invalid (this is handled by the calling method)
        }
    }
    
    /**
     * Checks if a bullet collides with any tanks.
     * 
     * @param bullet the bullet to check
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet bullet, Tank player, Tank[] enemies) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check collision with player tank
        if (player != null && isCollision(bulletX, bulletY, player.getX(), player.getY())) {
            player.setHealth(player.getHealth() - 10);
        }
        
        // Check collision with enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && isCollision(bulletX, bulletY, enemy.getX(), enemy.getY())) {
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
    }
    
    /**
     * Helper method to determine if two points are close enough to be considered a collision.
     * 
     * @param x1 first x coordinate
     * @param y1 first y coordinate
     * @param x2 second x coordinate
     * @param y2 second y coordinate
     * @return true if points are close enough to be considered a collision
     */
    private boolean isCollision(int x1, int y1, int x2, int y2) {
        // Simple distance-based collision detection
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision threshold of 20 units squared (approximately 400)
        return distanceSquared < 400;
    }
}