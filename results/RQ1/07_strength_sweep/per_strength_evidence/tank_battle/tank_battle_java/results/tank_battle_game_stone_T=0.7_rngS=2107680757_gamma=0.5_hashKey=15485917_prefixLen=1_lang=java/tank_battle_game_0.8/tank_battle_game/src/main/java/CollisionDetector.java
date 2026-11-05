/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets going out of map boundaries.
     *
     * @param game the Game instance containing all game entities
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
        
        // Check if bullets go out of map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            int[] boundaries = map.getBoundaries();
            if (bullet.getX() > boundaries[0] || bullet.getY() > boundaries[1]) {
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first game entity
     * @param entity2 the second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods
        // and some size (we'll use 20 as a default size for simplicity)
        int size = 20;
        return Math.abs(entity1.getX() - entity2.getX()) < size &&
               Math.abs(entity1.getY() - entity2.getY()) < size;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * This method updates the bullets array by removing the bullet at the given index.
     *
     * @param game the Game instance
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