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
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks/enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after hit
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after hit
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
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
        // Assuming both entities have getX(), getY() methods
        // and some concept of size (we'll use a fixed size for simplicity)
        int size1 = 20; // Size of entity1 (tank/bullet)
        int size2 = 20; // Size of entity2 (tank/bullet)
        
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Check if rectangles overlap
        return (x1 < x2 + size2 && x1 + size1 > x2 && 
                y1 < y2 + size2 && y1 + size1 > y2);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This is a simplified removal approach
        // In a more robust implementation, you might want to use a List instead
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            bullets[index] = null;
        }
    }
}