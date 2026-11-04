/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets going out of map bounds.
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
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of map bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove the bullet if it goes out of bounds
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and size properties
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Simple collision detection with fixed size (10x10 for tanks, 5x5 for bullets)
        // This is a basic implementation - in a real game, you'd want to pass size parameters
        int size1 = 10; // Size of tank
        int size2 = 5;  // Size of bullet
        
        return (Math.abs(x1 - x2) < (size1 + size2) / 2) &&
               (Math.abs(y1 - y2) < (size1 + size2) / 2);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Shift elements to fill the gap
            for (int i = index; i < bullets.length - 1; i++) {
                bullets[i] = bullets[i + 1];
            }
            // Set last element to null
            bullets[bullets.length - 1] = null;
        }
    }
}