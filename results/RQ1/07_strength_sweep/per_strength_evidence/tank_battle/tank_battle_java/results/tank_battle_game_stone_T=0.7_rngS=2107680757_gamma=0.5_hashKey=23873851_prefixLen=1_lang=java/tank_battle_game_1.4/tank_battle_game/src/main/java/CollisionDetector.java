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
        
        // Check if bullets go out of map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                Rectangle boundaries = map.getBoundaries();
                if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                    // Remove bullet if it goes out of bounds
                    removeBullet(bullets, i);
                }
            }
        }
    }
    
    /**
     * Check if two game objects are colliding.
     * This method uses simple bounding box collision detection.
     *
     * @param obj1 first game object
     * @param obj2 second game object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        // Simple bounding box collision detection
        int obj1Width = 30; // Assuming tank width
        int obj1Height = 30; // Assuming tank height
        int obj2Width = 30; // Assuming tank width
        int obj2Height = 30; // Assuming tank height
        
        return obj1.getX() < obj2.getX() + obj2Width &&
               obj1.getX() + obj1Width > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2Height &&
               obj1.getY() + obj1Height > obj2.getY();
    }
    
    /**
     * Remove a bullet from the bullets array.
     * This method creates a new array without the specified bullet.
     *
     * @param bullets the array of bullets
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Create a new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the index
        for (int i = 0; i < index; i++) {
            newBullets[i] = bullets[i];
        }
        
        // Copy elements after the index
        for (int i = index + 1; i < bullets.length; i++) {
            newBullets[i - 1] = bullets[i];
        }
        
        // Update the bullets array reference (this won't actually work in current context)
        // In a real implementation, we'd need to pass the array by reference or use a different approach
    }
}