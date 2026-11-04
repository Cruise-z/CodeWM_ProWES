/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null || !enemy.isAlive()) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.takeDamage(10);
                    // Remove the bullet
                    removeBullet(bullet);
                }
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive() && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.takeDamage(10);
                // Remove the bullet
                removeBullet(bullet);
            }
        }
    }
    
    /**
     * Checks boundary collisions for tanks against the map.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map with boundaries
     */
    public void checkBoundaryCollisions(Tank[] tanks, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null || !tank.isAlive()) continue;
            
            // Check if tank is outside map boundaries
            if (tank.getX() < boundaries.x || 
                tank.getY() < boundaries.y || 
                tank.getX() + tank.getWidth() > boundaries.x + boundaries.width ||
                tank.getY() + tank.getHeight() > boundaries.y + boundaries.height) {
                
                // Adjust tank position to stay within boundaries
                adjustPositionToBoundaries(tank, boundaries);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple circle-rectangle collision detection
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletRadius = bullet.getRadius();
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Find closest point on the rectangle to the circle
        int closestX = Math.max(tankX, Math.min(bulletX, tankX + tankWidth));
        int closestY = Math.max(tankY, Math.min(bulletY, tankY + tankHeight));
        
        // Calculate distance between circle center and closest point
        int distanceX = bulletX - closestX;
        int distanceY = bulletY - closestY;
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // Check if distance is less than or equal to bullet radius
        return distanceSquared <= (bulletRadius * bulletRadius);
    }
    
    /**
     * Removes a bullet from the game by setting it to null.
     * 
     * @param bullet The bullet to remove
     */
    private void removeBullet(Bullet bullet) {
        // This is a placeholder for actual bullet removal logic
        // In a real implementation, this would need to be integrated with the Game class
        // to properly manage the bullets array
    }
    
    /**
     * Adjusts a tank's position to keep it within map boundaries.
     * 
     * @param tank The tank to adjust
     * @param boundaries The map boundaries
     */
    private void adjustPositionToBoundaries(Tank tank, java.awt.Rectangle boundaries) {
        // Adjust x position
        if (tank.getX() < boundaries.x) {
            tank.setX(boundaries.x);
        } else if (tank.getX() + tank.getWidth() > boundaries.x + boundaries.width) {
            tank.setX(boundaries.x + boundaries.width - tank.getWidth());
        }
        
        // Adjust y position
        if (tank.getY() < boundaries.y) {
            tank.setY(boundaries.y);
        } else if (tank.getY() + tank.getHeight() > boundaries.y + boundaries.height) {
            tank.setY(boundaries.y + boundaries.height - tank.getHeight());
        }
    }
}