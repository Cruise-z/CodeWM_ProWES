/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between the player tank, enemy tanks, and bullets.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @return A 2D boolean array where rows represent tanks and columns represent bullets.
     *         True indicates a collision between that tank and bullet.
     */
    public boolean[][] detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
        // Initialize collision matrix with appropriate dimensions
        // First row is for player, remaining rows are for enemies
        boolean[][] collisions = new boolean[enemies.length + 1][bullets.length];
        
        // Check collisions for each bullet against all tanks
        for (int b = 0; b < bullets.length; b++) {
            Bullet bullet = bullets[b];
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                collisions[0][b] = true;
            }
            
            // Check collision with enemy tanks
            for (int e = 0; e < enemies.length; e++) {
                if (isColliding(enemies[e], bullet)) {
                    collisions[e + 1][b] = true;
                }
            }
        }
        
        return collisions;
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * 
     * @param tank The tank to check
     * @param bullet The bullet to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection using distance between centers
        // For a more accurate implementation, consider using bounding boxes or circles
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate squared distance to avoid expensive square root operation
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Define collision threshold (simplified for this implementation)
        // In a real game, this would be based on actual tank and bullet sizes
        int collisionThresholdSquared = 50; // Arbitrary threshold
        
        return distanceSquared <= collisionThresholdSquared;
    }
}