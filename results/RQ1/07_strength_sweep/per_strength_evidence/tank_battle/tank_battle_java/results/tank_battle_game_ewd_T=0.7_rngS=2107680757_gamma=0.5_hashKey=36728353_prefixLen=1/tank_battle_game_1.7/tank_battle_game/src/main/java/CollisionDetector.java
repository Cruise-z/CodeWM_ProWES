/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions between all bullets and tanks,
     * and determines if any entities have gone out of map bounds.
     *
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check if bullet is out of map bounds
                if (!mapBounds.contains(bullets[i].getX(), bullets[i].getY())) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with player tank
                if (player != null && isColliding(bullets[i], player)) {
                    // Handle collision with player
                    bullets[i] = null;
                    player.setHealth(player.getHealth() - 10);
                    continue;
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullets[i], enemy)) {
                        // Handle collision with enemy
                        bullets[i] = null;
                        enemy.setHealth(enemy.getHealth() - 10);
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding based on their positions.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 20x20 pixels
        int tankX = entity2.getX();
        int tankY = entity2.getY();
        int bulletX = entity1.getX();
        int bulletY = entity1.getY();
        
        // Collision occurs if bullet is within tank's bounding box
        return (bulletX >= tankX && bulletX <= tankX + 20 &&
                bulletY >= tankY && bulletY <= tankY + 20);
    }
}