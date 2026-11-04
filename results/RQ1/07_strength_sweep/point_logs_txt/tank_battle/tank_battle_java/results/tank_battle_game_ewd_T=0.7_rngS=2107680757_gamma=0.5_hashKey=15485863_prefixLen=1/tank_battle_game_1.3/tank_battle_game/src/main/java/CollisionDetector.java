/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check if bullet is out of bounds
                if (!map.isWithinBoundaries(bulletX, bulletY)) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with player tank
                if (player != null && isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bullet, enemies[j])) {
                        // Reduce enemy health
                        enemies[j].setHealth(enemies[j].getHealth() - 10);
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
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple distance-based collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate squared distance to avoid sqrt operation
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision radius of 20 for simplicity
        int collisionRadius = 20;
        int collisionRadiusSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionRadiusSquared;
    }
}