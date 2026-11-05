/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when tanks, bullets, and map boundaries interact.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, as well as
     * boundary collisions for bullets.
     *
     * @param game the Game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    bullets[i] = null;
                    break;
                }
            }
            
            // Check boundary collision for bullet
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove the bullet if it goes out of bounds
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This simple implementation uses bounding box collision detection.
     *
     * @param entity1 the first game entity
     * @param entity2 the second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a size
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define collision radius (simple square collision)
        int collisionRadius = 10;
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}