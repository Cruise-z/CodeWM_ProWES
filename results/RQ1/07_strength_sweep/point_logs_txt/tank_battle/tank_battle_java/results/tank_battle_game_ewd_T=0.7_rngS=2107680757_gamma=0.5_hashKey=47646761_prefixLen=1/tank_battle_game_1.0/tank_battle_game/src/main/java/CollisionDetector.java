/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core rules for detecting when bullets hit tanks
 * and when tanks collide with map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates scores and removes collided bullets and tanks.
     *
     * @param game The game instance containing all entities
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
            if (isColliding(player, bullet)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) continue;
                
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    // Remove enemy if health is zero or less
                    if (enemy.getHealth() <= 0) {
                        enemies[j] = null;
                    }
                    break;
                }
            }
        }
        
        // Check if tanks are colliding with map boundaries
        checkBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkBoundaryCollisions(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding based on their positions.
     * Simple collision detection using distance comparison.
     *
     * @param entity1 First entity
     * @param entity2 Second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Simple distance-based collision detection
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both entities have a radius of 20 units for collision
        int collisionRadius = 20;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Checks if a tank is colliding with map boundaries.
     * Adjusts tank position if it goes out of bounds.
     *
     * @param tank Tank to check
     * @param map  Game map
     */
    private void checkBoundaryCollisions(Tank tank, Map map) {
        int x = tank.getX();
        int y = tank.getY();
        int width = map.getWidth();
        int height = map.getHeight();
        
        // Adjust position if tank is outside map boundaries
        if (x < 0) {
            tank.setX(0);
        } else if (x > width) {
            tank.setX(width);
        }
        
        if (y < 0) {
            tank.setY(0);
        } else if (y > height) {
            tank.setY(height);
        }
    }
}