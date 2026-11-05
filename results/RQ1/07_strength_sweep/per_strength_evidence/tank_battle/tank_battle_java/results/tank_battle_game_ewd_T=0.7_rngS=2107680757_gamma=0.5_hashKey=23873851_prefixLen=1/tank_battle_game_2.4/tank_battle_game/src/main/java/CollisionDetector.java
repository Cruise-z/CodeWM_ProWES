/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the health of tanks and removes collided bullets.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and player tank
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits player
            if (isColliding(player, bullet)) {
                // Reduce player health
                int currentHealth = player.getHealth();
                player.setHealth(currentHealth - 10);
                
                // Remove the bullet
                bullets[i] = null;
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet hits enemy
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    int currentHealth = enemy.getHealth();
                    enemy.setHealth(currentHealth - 10);
                    
                    // Remove the bullet
                    bullets[i] = null;
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
        
        // Check if bullets go out of bounds and remove them
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simplified collision detection using bounding boxes
        // Assuming each tank has a size of 20x20 pixels
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Simple distance-based collision detection
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Collision radius (assuming tank size of 20x20)
        int collisionRadius = 20;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Reuse the existing method by swapping parameters
        return isColliding(entity2, entity1);
    }
}