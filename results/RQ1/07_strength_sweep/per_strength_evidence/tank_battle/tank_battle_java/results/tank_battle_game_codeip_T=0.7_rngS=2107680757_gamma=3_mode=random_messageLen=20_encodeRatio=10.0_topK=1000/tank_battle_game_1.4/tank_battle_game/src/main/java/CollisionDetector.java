/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Checks if a bullet collides with a tank.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     */
    public void checkTankCollision(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return;
        }
        
        // Simple collision detection: if bullet and tank are at the same position
        if (bullet.getX() == tank.getX() && bullet.getY() == tank.getY()) {
            tank.takeDamage(25); // Apply damage to tank
        }
    }
    
    /**
     * Checks if a bullet collides with map boundaries.
     * 
     * @param bullet the bullet to check
     * @param boundaries the map boundaries as a rectangle
     */
    public void checkBoundaryCollision(Bullet bullet, Rectangle boundaries) {
        if (bullet == null || boundaries == null) {
            return;
        }
        
        // Check if bullet is outside map boundaries
        if (bullet.getX() < boundaries.x || 
            bullet.getX() > boundaries.x + boundaries.width ||
            bullet.getY() < boundaries.y || 
            bullet.getY() > boundaries.y + boundaries.height) {
            // Mark bullet as inactive (it's out of bounds)
            // In a real implementation, this might involve removing the bullet
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check
     * @param boundaries the map boundaries as a rectangle
     */
    public void checkBoundaryCollision(Tank tank, Rectangle boundaries) {
        if (tank == null || boundaries == null) {
            return;
        }
        
        // Check if tank is outside map boundaries
        if (tank.getX() < boundaries.x || 
            tank.getX() > boundaries.x + boundaries.width ||
            tank.getY() < boundaries.y || 
            tank.getY() > boundaries.y + boundaries.height) {
            // Handle boundary collision (e.g., stop tank movement or apply penalty)
            // In a real implementation, this might involve adjusting tank position
        }
    }
}