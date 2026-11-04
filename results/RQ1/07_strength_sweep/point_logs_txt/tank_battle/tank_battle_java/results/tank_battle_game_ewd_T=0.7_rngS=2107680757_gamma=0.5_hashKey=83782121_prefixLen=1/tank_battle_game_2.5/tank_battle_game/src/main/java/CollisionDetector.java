/**
 * CollisionDetector class handles collision detection between game entities.
 * It provides methods to detect collisions between bullets and tanks,
 * as well as collisions between tanks and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            // Handle hit - reduce enemy health
                            enemy.setHealth(enemy.getHealth() - 10);
                        }
                    }
                }
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    if (isColliding(bullet, player)) {
                        // Handle hit - reduce player health
                        player.setHealth(player.getHealth() - 10);
                    }
                }
            }
        }
    }

    /**
     * Detects boundary collisions between tanks and the map.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map containing boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        if (map == null || tanks == null) {
            return;
        }
        
        Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank != null && tank.getHealth() > 0) {
                // Check if tank is outside map boundaries
                if (tank.getX() < boundaries.x || 
                    tank.getX() > boundaries.x + boundaries.width ||
                    tank.getY() < boundaries.y || 
                    tank.getY() > boundaries.y + boundaries.height) {
                    
                    // Handle boundary collision - reduce tank health
                    tank.setHealth(tank.getHealth() - 5);
                }
            }
        }
    }
    
    /**
     * Checks if two game entities (bullet and tank) are colliding.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on distance
        // In a more advanced implementation, this could use bounding boxes
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Assume collision if distance is less than a threshold (e.g., 15 pixels)
        return distance < 15;
    }
}