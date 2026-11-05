/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets going out of bounds.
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
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !isWithinBounds(bullet, map)) {
                // Remove bullet that went out of bounds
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
        // Simple rectangle-based collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a size of 10x10 for collision detection
        int size = 10;
        
        return x1 < x2 + size && x1 + size > x2 && y1 < y2 + size && y1 + size > y2;
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Map map) {
        // Get map boundaries
        int minX = map.getBoundaries().x;
        int minY = map.getBoundaries().y;
        int maxX = minX + map.getBoundaries().width;
        int maxY = minY + map.getBoundaries().height;
        
        // Check if bullet position is within boundaries
        return bullet.getX() >= minX && bullet.getX() <= maxX &&
               bullet.getY() >= minY && bullet.getY() <= maxY;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This method would need to be implemented properly
        // For now, we'll leave it as a placeholder since the exact implementation
        // depends on how the bullets array is managed in the Game class
        // In a real implementation, this would properly remove the bullet
        // from the bullets array in the game
    }
}