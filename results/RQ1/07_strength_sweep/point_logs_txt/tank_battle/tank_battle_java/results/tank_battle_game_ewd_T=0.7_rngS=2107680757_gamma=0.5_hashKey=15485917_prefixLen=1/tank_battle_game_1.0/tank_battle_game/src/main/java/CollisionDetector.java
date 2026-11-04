/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * Updates the state of collided entities accordingly.
     *
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player player tank
     * @param map game map for boundary checks
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet from array (mark as null)
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bulletX, bulletY, player.getX(), player.getY())) {
                // Handle player hit
                player.getHealth(); // This would typically reduce player health
                // Remove bullet from array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bulletX, bulletY, enemy.getX(), enemy.getY())) {
                    // Handle enemy hit
                    enemy.getHealth(); // This would typically reduce enemy health
                    // Remove bullet from array
                    bullets[i] = null;
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Determines if two game objects are colliding based on their positions.
     * Uses a simple distance-based collision detection method.
     *
     * @param x1 x coordinate of first object
     * @param y1 y coordinate of first object
     * @param x2 x coordinate of second object
     * @param y2 y coordinate of second object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(int x1, int y1, int x2, int y2) {
        // Simple collision detection: check if distance between points is less than threshold
        // Using squared distance to avoid expensive square root calculation
        final int COLLISION_THRESHOLD_SQUARED = 25; // 5 pixels squared
        
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        return distanceSquared <= COLLISION_THRESHOLD_SQUARED;
    }
}