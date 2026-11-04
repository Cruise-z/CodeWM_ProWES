/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and player tank
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                if (isColliding(bullet, player)) {
                    // Handle collision with player
                    player.setHealth(player.getHealth() - 10);
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Handle collision with enemy
                        enemy.setHealth(enemy.getHealth() - 10);
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a bullet collides with a tank.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
    
    /**
     * Checks if bullets collide with map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param map the game map
     */
    public void checkMapBoundaries(Bullet[] bullets, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is outside map boundaries
                if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                    // Remove bullet (set to null) when it goes out of bounds
                    // Note: In a real implementation, we would need to manage
                    // the array properly to remove the bullet
                }
            }
        }
    }
}