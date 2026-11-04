/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, and removes
     * bullets that have collided or gone out of bounds.
     *
     * @param game the game instance containing all entities to check for collisions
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
        
        // Check if bullets are out of bounds and remove them
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !isWithinBounds(bullet, map)) {
                removeBullet(game, i);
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
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 && 
               entity1.getX() + 10 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&
               entity1.getY() + 10 > entity2.getY();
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