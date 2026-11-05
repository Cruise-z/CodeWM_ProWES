/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions between bullets and tanks, and removes bullets
     * that go out of bounds or hit something.
     *
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet by setting it to null
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Handle collision with player
                player.setHealth(player.getHealth() - 10);
                // Remove bullet by setting it to null
                bullets[i] = null;
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    // Handle collision with enemy
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet by setting it to null
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * This is a simple point-in-rectangle collision check.
     *
     * @param tank The tank to check
     * @param bullet The bullet to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank is represented as a point (for simplicity in this basic implementation)
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Simple distance-based collision check
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming tank has a radius of 20 for collision detection
        int collisionRadius = 20;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}