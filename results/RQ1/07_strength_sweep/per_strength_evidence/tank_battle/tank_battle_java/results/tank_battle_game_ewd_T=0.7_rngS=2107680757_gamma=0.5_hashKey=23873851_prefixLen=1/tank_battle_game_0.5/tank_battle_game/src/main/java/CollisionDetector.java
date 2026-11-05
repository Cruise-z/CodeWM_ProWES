/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, as well as
     * bullets going out of map boundaries.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle player hit
                player.takeDamage(10);
                // Remove the bullet
                game.removeBullet(i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.takeDamage(10);
                    // Remove the bullet
                    game.removeBullet(i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check if bullet is outside map boundaries
            if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                // Remove the bullet
                game.removeBullet(i);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a radius of 10 for collision detection
        int radius1 = 10;
        int radius2 = 10;
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Check if distance is less than sum of radii
        return distanceSquared <= (radius1 + radius2) * (radius1 + radius2);
    }
}

/**
 * GameEntity interface represents a game entity that can be involved in collision detection.
 */
interface GameEntity {
    /**
     * Gets the x coordinate of the entity.
     *
     * @return x coordinate
     */
    int getX();
    
    /**
     * Gets the y coordinate of the entity.
     *
     * @return y coordinate
     */
    int getY();
}