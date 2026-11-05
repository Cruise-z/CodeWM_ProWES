/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for bullet-tank collisions and bullet-map boundary collisions.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Damage player tank
                    player.setHealth(player.getHealth() - 1);
                    // Remove bullet
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(bullet, enemy)) {
                        // Damage enemy tank
                        enemy.setHealth(enemy.getHealth() - 1);
                        // Remove bullet
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Simple bounding box collision detection.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision check
        // Assuming both entities have getX(), getY() methods and a size
        // For simplicity, we'll assume a fixed size for tanks and bullets
        int entity1X = entity1.getX();
        int entity1Y = entity1.getY();
        int entity2X = entity2.getX();
        int entity2Y = entity2.getY();
        
        // Define a simple collision radius for basic collision detection
        int collisionRadius = 15;
        
        // Calculate distance between centers
        int dx = entity1X - entity2X;
        int dy = entity1Y - entity2Y;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}