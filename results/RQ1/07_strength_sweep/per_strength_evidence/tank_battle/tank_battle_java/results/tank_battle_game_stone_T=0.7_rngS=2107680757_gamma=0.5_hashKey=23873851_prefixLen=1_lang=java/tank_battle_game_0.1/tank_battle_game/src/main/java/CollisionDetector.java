/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * Checks for collisions between bullets and tanks, and updates game state accordingly.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                // Note: In a real implementation, we might want to remove it from the array
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.takeDamage(25); // Player takes damage from bullet
                // In a real implementation, we would remove the bullet here
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.takeDamage(25); // Enemy takes damage from bullet
                    // In a real implementation, we would remove the bullet here
                    break; // Break after first collision to avoid multiple hits
                }
            }
        }
    }
    
    /**
     * Check if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 first game entity (bullet or tank)
     * @param entity2 second game entity (bullet or tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a fixed size
        
        // Define a simple collision radius for tanks and bullets
        final int COLLISION_RADIUS = 10;
        
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= COLLISION_RADIUS * COLLISION_RADIUS;
    }
}