/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting when entities collide.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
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
            if (isColliding(player, bullet)) {
                player.takeDamage(10); // Reduce player health
                // Remove the bullet from the array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(20); // Reduce enemy health
                    // Remove the bullet from the array
                    bullets[i] = null;
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (bullet.getX() > map.getWidth() || bullet.getX() < 0 ||
                bullet.getY() > map.getHeight() || bullet.getY() < 0) {
                // Remove the bullet from the array
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * For simplicity, this uses a basic distance-based collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple distance-based collision detection
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume a collision radius of 20 units for simplicity
        return distanceSquared < 400; // 20^2
    }
    
    /**
     * Checks if two entities are colliding.
     * For simplicity, this uses a basic distance-based collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        return isColliding(entity2, entity1);
    }
}