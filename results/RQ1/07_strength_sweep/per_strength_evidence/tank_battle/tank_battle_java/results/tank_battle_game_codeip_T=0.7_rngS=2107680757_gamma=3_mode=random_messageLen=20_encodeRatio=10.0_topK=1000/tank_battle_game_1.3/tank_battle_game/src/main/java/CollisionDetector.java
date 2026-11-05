/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets and tanks.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player player tank
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and player tank
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                if (isColliding(bullet, player)) {
                    // Handle collision with player
                    player.takeDamage();
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                for (Bullet bullet : bullets) {
                    if (bullet != null) {
                        if (isColliding(bullet, enemy)) {
                            // Handle collision with enemy
                            enemy.takeDamage();
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on position
        // In a real implementation, this might use more sophisticated methods
        // like bounding box or circle collision detection
        return (bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
    }
}