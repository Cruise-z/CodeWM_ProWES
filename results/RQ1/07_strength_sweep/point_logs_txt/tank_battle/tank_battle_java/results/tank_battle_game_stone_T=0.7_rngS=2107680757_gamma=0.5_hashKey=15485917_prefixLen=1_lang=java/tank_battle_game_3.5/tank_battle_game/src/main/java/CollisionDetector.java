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
                        // In a more sophisticated implementation, we might mark bullet as inactive
                    }
                }
            }
            
            // Check against player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove bullet after collision
                }
            }
        }
    }
    
    /**
     * Detects boundary collisions for tanks.
     * Prevents tanks from moving outside the map boundaries.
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
            
            // Get tank position
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Get map boundaries
            int mapWidth = map.getWidth();
            int mapHeight = map.getHeight();
            
            // Check if tank is outside boundaries
            if (tankX < 0) {
                tank.setX(0);
            } else if (tankX > mapWidth) {
                tank.setX(mapWidth);
            }
            
            if (tankY < 0) {
                tank.setY(0);
            } else if (tankY > mapHeight) {
                tank.setY(mapHeight);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple rectangle intersection for collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simplified collision detection using bounding boxes
        // Assuming tank and bullet have a simple rectangular shape
        // Bullet size: 5x5 pixels
        // Tank size: 30x30 pixels
        
        int bulletX = entity1.getX();
        int bulletY = entity1.getY();
        int tankX = entity2.getX();
        int tankY = entity2.getY();
        
        // Check if bullet's bounding box intersects with tank's bounding box
        return (bulletX >= tankX && bulletX <= tankX + 30 &&
                bulletY >= tankY && bulletY <= tankY + 30);
    }
}