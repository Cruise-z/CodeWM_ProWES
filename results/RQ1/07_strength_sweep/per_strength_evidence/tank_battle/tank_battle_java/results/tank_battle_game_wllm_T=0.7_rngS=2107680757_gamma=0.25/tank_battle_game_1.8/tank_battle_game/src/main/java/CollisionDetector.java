/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions between bullets and tanks, and removes
     * bullets that go out of bounds.
     *
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision with player
                // For simplicity, we'll just remove the bullet
                bullets[i] = null;
                // Reduce player health or handle other collision effects here
                // player.takeDamage(); // This would be implemented in Tank class
                continue;
            }
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    // For simplicity, we'll just remove the bullet
                    bullets[i] = null;
                    // Remove enemy or reduce its health
                    // enemy.takeDamage(); // This would be implemented in Tank class
                    enemies[j] = null;
                    break;
                }
            }
            
            // Check if bullet is out of map bounds
            if (!map.isBulletWithinBounds(bullet)) {
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * This is a simple point-in-rectangle collision detection.
     *
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 30x30 pixels for collision detection
        int tankSize = 30;
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return (bulletX >= tankX && bulletX <= tankX + tankSize &&
                bulletY >= tankY && bulletY <= tankY + tankSize);
    }
}