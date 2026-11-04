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
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(bullet, game);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(bullet, game);
                    break;
                }
            }
        }
        
        // Check if bullets go out of map bounds
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                removeBullet(bullet, game);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a size of 20x20 for collision detection
        int size = 20;
        
        return (x1 < x2 + size && x1 + size > x2 && y1 < y2 + size && y1 + size > y2);
    }
    
    /**
     * Removes a bullet from the game.
     * 
     * @param bullet the bullet to remove
     * @param game the game instance
     */
    private void removeBullet(Bullet bullet, Game game) {
        // This is a simplified implementation
        // In a real implementation, this would properly remove the bullet from the array
        // For now, we'll just set it to null in the array
        Bullet[] bullets = game.getBullets();
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}