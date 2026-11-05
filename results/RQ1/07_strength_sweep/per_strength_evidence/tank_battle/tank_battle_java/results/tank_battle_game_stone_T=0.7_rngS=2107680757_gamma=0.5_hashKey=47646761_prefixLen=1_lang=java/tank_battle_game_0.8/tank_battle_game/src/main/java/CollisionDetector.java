/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when bullets hit tanks and when
 * tanks collide with map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Checks each bullet against all tanks (both player and enemies).
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check each bullet against all enemies and the player
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue; // Skip null bullets
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                // In a real implementation, we would remove the bullet here
                // For now, we'll just mark it as hit
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue; // Skip null enemies
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    // In a real implementation, we would remove the bullet here
                    // For now, we'll just mark it as hit
                    break; // Break after first hit to avoid multiple hits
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
        // Simple collision detection based on distance
        // In a real implementation, this might use more precise collision detection
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both bullet and tank have a radius of 5 for collision detection
        int collisionRadius = 5;
        return distanceSquared <= (collisionRadius * collisionRadius);
    }
    
    /**
     * Checks if tanks collide with map boundaries.
     * 
     * @param tanks array of tanks to check for boundary collisions
     * @param map the map to check against
     */
    public void checkMapBoundaries(Tank[] tanks, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        int mapWidth = boundaries.getWidth();
        int mapHeight = boundaries.getHeight();
        
        // Check each tank against map boundaries
        for (Tank tank : tanks) {
            if (tank == null) {
                continue; // Skip null tanks
            }
            
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Check if tank is outside map boundaries
            if (tankX < 0 || tankX > mapWidth || tankY < 0 || tankY > mapHeight) {
                // Handle boundary collision
                // In a real implementation, this might reverse direction or destroy tank
                tank.setHealth(0); // Simple approach: destroy tank on boundary hit
            }
        }
    }
}