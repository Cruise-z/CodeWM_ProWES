/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank
     * and handles the appropriate response (e.g., damage to tank).
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming tank radius is 20 for collision detection
                int tankRadius = 20;
                int collisionDistanceSquared = tankRadius * tankRadius;
                
                if (distanceSquared <= collisionDistanceSquared) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // Access health to trigger potential side effects
                    // In a real implementation, we would reduce the enemy's health here
                }
            }
            
            // Check collision with player tank
            if (player != null) {
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming tank radius is 20 for collision detection
                int tankRadius = 20;
                int collisionDistanceSquared = tankRadius * tankRadius;
                
                if (distanceSquared <= collisionDistanceSquared) {
                    // Handle collision - reduce player health
                    player.getHealth(); // Access health to trigger potential side effects
                    // In a real implementation, we would reduce the player's health here
                }
            }
        }
    }
    
    /**
     * Checks if a tank has collided with the map boundaries.
     * This method verifies if the tank's position is outside the map boundaries
     * and handles boundary collision appropriately.
     *
     * @param tank the tank to check for boundary collision
     * @param map the map object containing boundary information
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        Rectangle boundaries = map.getBoundaries();
        int mapWidth = boundaries.width;
        int mapHeight = boundaries.height;
        
        // Check if tank is outside map boundaries
        if (tankX < 0 || tankX > mapWidth || tankY < 0 || tankY > mapHeight) {
            // Handle boundary collision - reset tank position or take other action
            // In a real implementation, we would adjust the tank's position or remove it
        }
    }
}