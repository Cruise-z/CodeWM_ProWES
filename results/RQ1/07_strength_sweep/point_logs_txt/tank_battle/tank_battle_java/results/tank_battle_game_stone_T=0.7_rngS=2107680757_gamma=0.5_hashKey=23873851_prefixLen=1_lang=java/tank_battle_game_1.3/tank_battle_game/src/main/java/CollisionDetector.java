/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the current game instance containing all entities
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
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after collision
                removeBullet(bullets, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after collision
                    removeBullet(bullets, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet that went out of bounds
                removeBullet(bullets, i);
            }
        }
    }
    
    /**
     * Check if two game entities are colliding.
     * Simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have a size of 30x30 pixels
        int entity1X = entity1.getX();
        int entity1Y = entity1.getY();
        int entity2X = entity2.getX();
        int entity2Y = entity2.getY();
        
        // Collision occurs if rectangles overlap
        return (entity1X < entity2X + 30 && 
                entity1X + 10 > entity2X && 
                entity1Y < entity2Y + 30 && 
                entity1Y + 10 > entity2Y);
    }
    
    /**
     * Remove a bullet from the array by shifting elements.
     *
     * @param bullets array of bullets
     * @param index index of bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Shift elements to remove the bullet at the specified index
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i + 1];
        }
        // Set last element to null
        bullets[bullets.length - 1] = null;
    }
}