/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank.
     * 
     * @param bullets array of bullets to check
     * @param enemies array of enemy tanks to check
     * @param player player tank to check
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision: reduce health of tank and remove bullet
                    enemy.setHealth(enemy.getHealth() - 10);
                    // In a real implementation, we would mark the bullet for removal
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision: reduce health of player and remove bullet
                player.setHealth(player.getHealth() - 10);
                // In a real implementation, we would mark the bullet for removal
            }
        }
    }
    
    /**
     * Detects boundary collisions between tanks and map boundaries.
     * This method checks if any tank has moved outside the map boundaries.
     * 
     * @param tanks array of tanks to check
     * @param map the game map
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null) continue;
            
            // Check if tank is outside map boundaries
            if (tank.getX() < boundaries.getX() || 
                tank.getX() > boundaries.getX() + boundaries.getWidth() ||
                tank.getY() < boundaries.getY() || 
                tank.getY() > boundaries.getY() + boundaries.getHeight()) {
                // Handle boundary collision: reduce tank health or reset position
                tank.setHealth(tank.getHealth() - 5);
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet is within tank's area
        // Assuming tank is represented as a square of size 20x20
        int tankSize = 20;
        int bulletSize = bullet.getSize();
        
        // Check if bullet's center is within tank's bounds
        return (bullet.getX() >= tank.getX() && 
                bullet.getX() <= tank.getX() + tankSize &&
                bullet.getY() >= tank.getY() && 
                bullet.getY() <= tank.getY() + tankSize);
    }
}