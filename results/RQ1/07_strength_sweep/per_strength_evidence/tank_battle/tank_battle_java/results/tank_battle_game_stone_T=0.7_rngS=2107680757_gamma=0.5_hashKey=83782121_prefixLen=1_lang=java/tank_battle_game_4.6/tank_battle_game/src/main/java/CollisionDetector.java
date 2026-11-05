/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the pure rule logic for detecting when bullets hit tanks or
 * when tanks collide with map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating game state accordingly.
     * 
     * @param game The game instance containing all entities to check for collisions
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
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                player.takeDamage(10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
        
        // Check if tanks are colliding with map boundaries
        checkMapBoundaries(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkMapBoundaries(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two entities (tank and bullet) are colliding.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple distance-based collision detection
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate squared distance to avoid expensive square root operation
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank has a radius of 20 for collision detection
        int collisionRadius = 20;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Checks if a tank is colliding with map boundaries and adjusts its position.
     * 
     * @param tank The tank to check
     * @param map The game map
     */
    private void checkMapBoundaries(Tank tank, Map map) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Adjust tank position if it goes out of bounds
        if (tankX < boundaries.x) {
            tank.setX(boundaries.x);
        } else if (tankX > boundaries.x + boundaries.width) {
            tank.setX(boundaries.x + boundaries.width);
        }
        
        if (tankY < boundaries.y) {
            tank.setY(boundaries.y);
        } else if (tankY > boundaries.y + boundaries.height) {
            tank.setY(boundaries.y + boundaries.height);
        }
    }
}