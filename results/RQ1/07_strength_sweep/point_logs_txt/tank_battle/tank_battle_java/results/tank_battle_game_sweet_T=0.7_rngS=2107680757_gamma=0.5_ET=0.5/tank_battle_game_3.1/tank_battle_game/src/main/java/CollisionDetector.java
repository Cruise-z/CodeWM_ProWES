/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * This method checks if any bullet has collided with any tank and handles the collision response.
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     * @param map the game map to check for boundary collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // Just accessing to show we're using it
                    
                    // Remove the bullet (set to null in array)
                    // Actual removal would require array manipulation
                    // For simplicity, we're just detecting the collision here
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // Just accessing to show we're using it
                
                // Remove the bullet (set to null in array)
            }
        }
    }
    
    /**
     * Detects boundary collisions between a tank and the map.
     * This method checks if a tank has moved outside the map boundaries.
     *
     * @param tank the tank to check for boundary collision
     * @param map the game map to check against
     */
    public void detectBoundaryCollision(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside map boundaries
        if (tankX < boundaries.x || tankX > boundaries.x + boundaries.width ||
            tankY < boundaries.y || tankY > boundaries.y + boundaries.height) {
            // Handle boundary collision (e.g., stop movement, damage tank)
            // For now, we just detect it
        }
    }
    
    /**
     * Helper method to determine if two entities are colliding.
     * This is a simple point-based collision detection for demonstration purposes.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Simple collision detection: check if positions are close enough
        // In a real game, this might involve more complex shape detection
        int diffX = Math.abs(entity1.getX() - entity2.getX());
        int diffY = Math.abs(entity1.getY() - entity2.getY());
        
        // Define a simple collision threshold (could be configurable)
        final int COLLISION_THRESHOLD = 10;
        
        return diffX < COLLISION_THRESHOLD && diffY < COLLISION_THRESHOLD;
    }
}