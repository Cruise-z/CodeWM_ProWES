/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as boundary collisions for bullets.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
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
            if (!map.isBulletWithinBoundaries(bullet)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(player, bullet)) {
                    player.takeDamage(10); // Damage player
                    bullets[i] = null; // Remove bullet
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip dead enemies
                if (enemy == null || !enemy.isAlive()) {
                    continue;
                }
                
                // Check collision
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(20); // Damage enemy
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple distance-based collision detection
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Collision threshold (adjustable)
        int collisionThreshold = 25; // 5 pixels radius squared
        
        return distanceSquared <= collisionThreshold;
    }
}