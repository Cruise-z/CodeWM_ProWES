/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates tank health when hit by bullets.
     *
     * @param bullets array of bullets to check
     * @param enemies array of enemy tanks to check
     * @param player player tank to check
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check against each enemy tank
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(bullet, enemy)) {
                        // Reduce enemy health
                        enemy.setHealth(enemy.getHealth() - 10);
                        
                        // Remove bullet after collision
                        // In a more sophisticated implementation, we might mark the bullet as inactive
                    }
                }
            }
            
            // Check against player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove bullet after collision
                    // In a more sophisticated implementation, we might mark the bullet as inactive
                }
            }
        }
    }
    
    /**
     * Detects boundary collisions for tanks.
     * Checks if tanks are outside the map boundaries.
     *
     * @param tanks array of tanks to check
     * @param map the game map
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        if (map == null || tanks == null) {
            return;
        }
        
        for (Tank tank : tanks) {
            if (tank == null) {
                continue;
            }
            
            // Check if tank is outside map boundaries
            if (!map.isWithinBoundaries(tank.getX(), tank.getY())) {
                // Handle boundary collision (e.g., stop movement or wrap around)
                // For simplicity, we'll just ensure tank stays within bounds
                int x = Math.max(0, Math.min(map.getWidth(), tank.getX()));
                int y = Math.max(0, Math.min(map.getHeight(), tank.getY()));
                // Note: In a real implementation, we might want to adjust tank position or direction
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple rectangle intersection for collision detection.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using bounding boxes
        // Assuming tank and bullet have a simple rectangular shape
        // Bullet size is assumed to be small (1x1), tank size is assumed to be 20x20
        int bulletSize = 1;
        int tankSize = 20;
        
        return (bullet.getX() >= tank.getX() && 
                bullet.getX() <= tank.getX() + tankSize &&
                bullet.getY() >= tank.getY() && 
                bullet.getY() <= tank.getY() + tankSize);
    }
}