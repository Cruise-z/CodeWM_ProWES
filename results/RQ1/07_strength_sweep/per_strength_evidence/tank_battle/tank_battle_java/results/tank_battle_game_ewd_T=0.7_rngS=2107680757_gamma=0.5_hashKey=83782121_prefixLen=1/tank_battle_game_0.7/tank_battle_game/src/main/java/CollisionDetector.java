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
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(25);
                    // Remove the bullet after collision
                    removeBullet(game, i);
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25);
                        // Remove the bullet after collision
                        removeBullet(game, i);
                        break;
                    }
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check if bullet is outside map boundaries
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two rectangular objects are colliding.
     *
     * @param obj1 first object
     * @param obj2 second object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This is a simplified removal approach
        // In a real implementation, you might want to use a more efficient data structure
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Create a new array without the bullet at the specified index
            Bullet[] newBullets = new Bullet[bullets.length - 1];
            int newIndex = 0;
            for (int i = 0; i < bullets.length; i++) {
                if (i != index) {
                    newBullets[newIndex++] = bullets[i];
                }
            }
            // Update the bullets array in the game
            // Note: This assumes the game class has a way to update its bullets array
            // For now, we'll leave this as a placeholder since the exact mechanism
            // depends on how the Game class manages its bullets array
        }
    }
}

/**
 * Interface for game objects that can be checked for collisions.
 * This interface is used to ensure consistent behavior across different game entities.
 */
interface GameObject {
    int getX();
    int getY();
    int getWidth();
    int getHeight();
}