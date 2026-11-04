/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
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
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions between bullets and tanks/enemies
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
            
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove the bullet if it goes out of bounds
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two game objects are colliding.
     * Uses simple rectangular collision detection.
     *
     * @param obj1 first game object
     * @param obj2 second game object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        // Simple rectangular collision detection
        // Assuming both objects have getX(), getY() methods
        // and some concept of size (we'll use a fixed size for simplicity)
        int obj1X = obj1.getX();
        int obj1Y = obj1.getY();
        int obj2X = obj2.getX();
        int obj2Y = obj2.getY();
        
        // Define a simple collision radius for each object
        final int COLLISION_RADIUS = 20;
        
        // Calculate distance between centers
        double dx = obj1X - obj2X;
        double dy = obj1Y - obj2Y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if distance is less than sum of radii
        return distance < (COLLISION_RADIUS + COLLISION_RADIUS);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the current game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This is a simplified removal approach
        // In a real implementation, you might want to use a more sophisticated
        // data structure for bullet management
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Mark bullet as null to indicate removal
            bullets[index] = null;
        }
    }
}